# Docker — Phase 1 Complete Notes
> Spring Boot 3.x | Maven | Java 17 | PostgreSQL | AWS ECR

---

## What is Docker?

Docker packages your app + all its dependencies into a single portable unit called an **image**. Run that image as a **container** on any machine — same behaviour everywhere.

| Term | Meaning |
|------|---------|
| `Image` | Blueprint / template (built once, stored in registry) |
| `Container` | Running instance of an image |
| `Dockerfile` | Recipe that describes how to build an image |
| `Registry` | Storage for images (Docker Hub, AWS ECR) |
| `Layer` | Each instruction in Dockerfile = one cached layer |

---

## Real World Value of Docker

**Without Docker — manual setup every time:**
```
ssh into EC2
apt install java-17
apt install postgresql
git clone repo
mvn package
java -jar app.jar
# if server dies → repeat everything from memory
```

**With Docker — one command:**
```
docker compose up --build
# everything starts automatically
# works on any machine, every time
```

| Problem | Docker Solution |
|---------|----------------|
| "Works on my machine" | Same image runs everywhere |
| Manual EC2 setup | docker compose up restores everything |
| New dev onboarding | clone → docker compose up → done in 5 mins |
| Server crash recovery | spin up new EC2 → docker compose up → restored |
| Multiple apps on one server | each app in isolated container, no conflicts |

---

## Multi-Stage Build — Core Concept

A Dockerfile can have multiple `FROM` instructions. Only what you explicitly `COPY` from Stage 1 survives into Stage 2. Everything else is thrown away.

| Stage | Contains | Size |
|-------|----------|------|
| Stage 1 (builder) | JDK + Maven → compiles code → fat JAR | ~600 MB |
| Stage 2 (runtime) | JRE only → runs the JAR | ~180 MB |

> **Result:** Final image is 3x smaller. Smaller = faster pulls, less attack surface, cheaper storage.

---

## The Dockerfile

> **Note:** Use `maven:3.9-eclipse-temurin-17-alpine` as base if your project has no `mvnw` file.

```dockerfile
FROM maven:3.9-eclipse-temurin-17-alpine AS builder
WORKDIR /app

COPY pom.xml ./
RUN mvn dependency:go-offline -B

COPY src ./src
RUN mvn package -DskipTests -B

FROM eclipse-temurin:17-jre-alpine
WORKDIR /app

RUN addgroup -S spring && adduser -S spring -G spring
USER spring

COPY --from=builder /app/target/*.jar app.jar

EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
```

---

## Dockerfile — Line by Line

### Stage 1 — Builder

| Line | Why |
|------|-----|
| `FROM maven:3.9-eclipse-temurin-17-alpine AS builder` | Image with Java 17 + Maven pre-installed. `AS builder` names this stage for reference later |
| `WORKDIR /app` | All commands run from `/app` inside container. Keeps files isolated from system dirs |
| `COPY pom.xml ./` | Copy dependency list FIRST — before source code (layer cache trick) |
| `RUN mvn dependency:go-offline -B` | Download all Maven deps into cache. `-B` = batch mode, no prompts. This layer is cached — skipped if pom.xml unchanged |
| `COPY src ./src` | Copy source code AFTER deps. Changes often — placing it late protects the dep cache |
| `RUN mvn package -DskipTests -B` | Compile and package into fat JAR. `-DskipTests` = tests run separately in CI pipeline |

### Stage 2 — Runtime

| Line | Why |
|------|-----|
| `FROM eclipse-temurin:17-jre-alpine` | Fresh start. JRE only (~180 MB vs ~600 MB JDK). No compiler needed to run a JAR |
| `WORKDIR /app` | Working directory in runtime container |
| `RUN addgroup -S spring && adduser -S spring -G spring` | Create non-root system user. `-S` = no home, no password, no login shell |
| `USER spring` | Switch to non-root user. Security best practice — never run as root |
| `COPY --from=builder /app/target/*.jar app.jar` | Bridge between stages. Grab only the JAR from Stage 1. Everything else stays behind |
| `EXPOSE 8080` | Documentation only — tells Docker this container uses port 8080. Doesn't actually open it |
| `ENTRYPOINT ["java", "-jar", "app.jar"]` | Array syntax (exec form) — runs java directly, no shell wrapper, so SIGTERM reaches Java for graceful shutdown |

---

## Layer Caching — Golden Rule

```
WRONG (slow)                    CORRECT (fast)
────────────────────            ────────────────────
COPY src ./src                  COPY pom.xml ./
COPY pom.xml ./                 RUN mvn dependency:go-offline
RUN mvn package                 COPY src ./src
                                RUN mvn package

Any .java change =              Any .java change =
re-downloads ALL deps           only recompiles
(2-5 min wasted)                dep layer stays cached
```

> **Rule:** Things that change rarely → top of Dockerfile. Things that change often (source code) → bottom.

---

## .dockerignore

Works like `.gitignore` — prevents files being sent to Docker daemon during build.

```
target/      # Maven build output — 100-200 MB, Docker recompiles anyway
.git/        # Git history — security risk + bloat
.idea/       # IntelliJ config — irrelevant to runtime
*.log        # Local log files — don't bake into image
```

---

## docker-compose.yml

Wires your Spring Boot app and PostgreSQL together with one command.

```yaml
services:
  postgres:
    image: postgres:15-alpine
    container_name: ecommerce_db
    environment:
      POSTGRES_DB: ecommerce_db
      POSTGRES_USER: postgres
      POSTGRES_PASSWORD: postgres
    ports:
      - "5432:5432"
    volumes:
      - postgres_data:/var/lib/postgresql/data
    healthcheck:
      test: ["CMD-SHELL", "pg_isready -U postgres"]
      interval: 10s
      timeout: 5s
      retries: 5

  app:
    build: .
    container_name: ecommerce_app
    ports:
      - "8080:8080"
    environment:
      SPRING_DATASOURCE_URL: jdbc:postgresql://postgres:5432/ecommerce_db
      SPRING_DATASOURCE_USERNAME: postgres
      SPRING_DATASOURCE_PASSWORD: postgres
      SPRING_JPA_HIBERNATE_DDL_AUTO: update
    depends_on:
      postgres:
        condition: service_healthy

volumes:
  postgres_data:
```

---

## docker-compose.yml — Key Concepts

| Concept | Explanation |
|---------|-------------|
| `image: postgres:15-alpine` | Pulls official Postgres — no manual install needed |
| `POSTGRES_DB/USER/PASSWORD` | Auto-creates DB, user, password on first start |
| `volumes: postgres_data` | Persists DB data — survives container restarts |
| `healthcheck: pg_isready` | Waits for Postgres to be truly ready before app starts |
| `build: .` | Builds image from your Dockerfile in current directory |
| `depends_on: condition: service_healthy` | App waits for Postgres healthcheck to pass before starting |
| `container_name` | Display label only — shows in `docker ps` |
| Service name `postgres` | The actual hostname — Docker's internal DNS resolves this automatically |

> **Key insight:** `container_name` is for you (shows in `docker ps`). The service name `postgres` is what Spring Boot uses as hostname to connect — Docker resolves it automatically inside the network.

---

## application.yml — Environment Variable Fallbacks

Wrap existing values with `${}` so the app works both locally and in Docker:

```yaml
datasource:
  url: ${SPRING_DATASOURCE_URL:jdbc:postgresql://your-rds-url:5432/ecommerce_db}
  username: ${SPRING_DATASOURCE_USERNAME:postgres}
  password: ${SPRING_DATASOURCE_PASSWORD:yourpassword}
  driver-class-name: org.postgresql.Driver
  hikari:
    connection-timeout: 20000
    maximum-pool-size: 10
    minimum-idle: 5
    idle-timeout: 300000
    pool-name: EcommerceHikariPool
```

| Run method | Env var set? | Connects to |
|------------|-------------|-------------|
| IntelliJ Run button | No | Falls back to RDS (your default) |
| `docker compose up` | Yes | Docker Postgres container |
| EC2 production | Yes | RDS via env var |

> **One file. Works in all three environments. No manual switching.**

---

## Port Conflict — Docker vs IntelliJ

Both try to use port 8080 — only one can run at a time.

```
Docker running on 8080 → start Eclipse → Port already in use → crash
```

**Simple rule:**
```
Developing / debugging  →  stop Docker first  →  run via Eclipse
Testing Docker          →  stop Eclipse first →  docker compose up
```

Stop Docker:
```bash
docker compose down
```

---

## Common Docker Commands

| Command | What it does |
|---------|-------------|
| `docker compose up --build` | Build image and start all containers |
| `docker compose up --build -d` | Same but runs in background |
| `docker compose down` | Stop and remove containers |
| `docker compose down -v` | Stop containers + delete DB volume (fresh start) |
| `docker compose logs -f app` | Follow live logs of app container |
| `docker ps` | List running containers |
| `docker images` | List all local images with sizes |
| `docker exec -it <id> sh` | Open shell inside running container |

---

## Common Mistakes

| # | Mistake | Fix |
|---|---------|-----|
| 1 | Copying source before `pom.xml` | Always copy `pom.xml` first — source changes will re-download all deps |
| 2 | JDK in runtime stage | Use JRE — ~180 MB vs ~600 MB, no compiler needed to run JAR |
| 3 | Running as root | Always create non-root user with `adduser -S` |
| 4 | `CMD java -jar app.jar` string form | Use array form `ENTRYPOINT ["java", "-jar", "app.jar"]` for proper signal handling |
| 5 | No `.dockerignore` | `target/` folder (100-200 MB) sent to Docker on every build |
| 6 | `version: '3.8'` in compose file | Remove it — obsolete in modern Docker Compose |
| 7 | Using `localhost` in datasource URL for Docker | Use service name `postgres` — Docker's internal DNS resolves it |

---

## AWS ECR — Push Image to Cloud

**ECR = Elastic Container Registry** — AWS's private Docker image storage.

```
Your Machine     →     ECR (cloud storage)     →     EC2 (pulls and runs)
docker push            732778637136.dkr.ecr            docker pull
                       .us-east-1.amazonaws.com         docker run
                       /ecommerce-app
```

### ECR Free Tier (verified March 2026)
- **500 MB free storage** per month for 1 year
- **EC2 → ECR pulls are free** (same AWS region)
- **Pushing images is always free**
- Your image compressed size: **119 MB** (23% of free tier)

### Push Commands

```bash
# 1. Login to ECR
aws ecr get-login-password --region us-east-1 | docker login \
  --username AWS \
  --password-stdin 732778637136.dkr.ecr.us-east-1.amazonaws.com

# 2. Tag your local image
docker tag backend-app:latest \
  732778637136.dkr.ecr.us-east-1.amazonaws.com/ecommerce-app:latest

# 3. Push to ECR
docker push \
  732778637136.dkr.ecr.us-east-1.amazonaws.com/ecommerce-app:latest

# 4. Verify
aws ecr list-images --repository-name ecommerce-app --region us-east-1
```

### IAM User for CLI (created: ecommerce-devops)
Policies attached:
- `AmazonEC2ContainerRegistryFullAccess`
- `AmazonEC2FullAccess`

---

## Your Image Sizes (actual)

| Image | Disk (local) | Compressed (ECR) |
|-------|-------------|-----------------|
| `backend-app:latest` | 363 MB | **119 MB** |
| `postgres:15-alpine` | 392 MB | 110 MB |

---

## Phase 1 Completion Checklist

```
✔ Dockerfile written          (multi-stage build)
✔ .dockerignore created
✔ docker-compose.yml          (app + postgres)
✔ application.yml updated     (env variable fallbacks)
✔ Docker Desktop installed
✔ Containers running locally
✔ API verified on localhost:8080
✔ IAM user created            (ecommerce-devops)
✔ AWS CLI configured
✔ Image pushed to ECR         (119 MB)
```

---

## What Comes Next

| Phase | Topic |
|-------|-------|
| Phase 1 remaining | Deploy from ECR to EC2 via Docker |
| Phase 2 | CI/CD with GitHub Actions — automate build + push + deploy on every git push |
| Phase 3 | Terraform — define all AWS infrastructure as code |