package com.ecommerce.app.dto.response;

import com.ecommerce.app.entity.User;
import java.time.LocalDateTime;

public class UserResponse {
    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private User.Role role;
    private boolean enabled;
    private LocalDateTime createdAt;

    public UserResponse() {}

    public UserResponse(Long id, String firstName, String lastName, String email,
                        String phone, User.Role role, boolean enabled, LocalDateTime createdAt) {
        this.id = id; this.firstName = firstName; this.lastName = lastName;
        this.email = email; this.phone = phone; this.role = role;
        this.enabled = enabled; this.createdAt = createdAt;
    }

    public static UserResponseBuilder builder() { return new UserResponseBuilder(); }

    public static class UserResponseBuilder {
        private Long id; private String firstName; private String lastName;
        private String email; private String phone; private User.Role role;
        private boolean enabled; private LocalDateTime createdAt;

        public UserResponseBuilder id(Long id) { this.id = id; return this; }
        public UserResponseBuilder firstName(String v) { this.firstName = v; return this; }
        public UserResponseBuilder lastName(String v) { this.lastName = v; return this; }
        public UserResponseBuilder email(String v) { this.email = v; return this; }
        public UserResponseBuilder phone(String v) { this.phone = v; return this; }
        public UserResponseBuilder role(User.Role v) { this.role = v; return this; }
        public UserResponseBuilder enabled(boolean v) { this.enabled = v; return this; }
        public UserResponseBuilder createdAt(LocalDateTime v) { this.createdAt = v; return this; }
        public UserResponse build() {
            return new UserResponse(id, firstName, lastName, email, phone, role, enabled, createdAt);
        }
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getFirstName() { return firstName; }
    public void setFirstName(String v) { this.firstName = v; }
    public String getLastName() { return lastName; }
    public void setLastName(String v) { this.lastName = v; }
    public String getEmail() { return email; }
    public void setEmail(String v) { this.email = v; }
    public String getPhone() { return phone; }
    public void setPhone(String v) { this.phone = v; }
    public User.Role getRole() { return role; }
    public void setRole(User.Role v) { this.role = v; }
    public boolean isEnabled() { return enabled; }
    public void setEnabled(boolean v) { this.enabled = v; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime v) { this.createdAt = v; }
}
