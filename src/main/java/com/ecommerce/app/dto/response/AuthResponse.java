package com.ecommerce.app.dto.response;

public class AuthResponse {
    private String accessToken;
    private String refreshToken;
    private String tokenType;
    private UserResponse user;

    public AuthResponse() {}

    public static AuthResponseBuilder builder() { return new AuthResponseBuilder(); }

    public static class AuthResponseBuilder {
        private String accessToken; private String refreshToken;
        private String tokenType = "Bearer"; private UserResponse user;

        public AuthResponseBuilder accessToken(String v) { this.accessToken = v; return this; }
        public AuthResponseBuilder refreshToken(String v) { this.refreshToken = v; return this; }
        public AuthResponseBuilder tokenType(String v) { this.tokenType = v; return this; }
        public AuthResponseBuilder user(UserResponse v) { this.user = v; return this; }
        public AuthResponse build() {
            AuthResponse r = new AuthResponse();
            r.accessToken = accessToken; r.refreshToken = refreshToken;
            r.tokenType = tokenType; r.user = user;
            return r;
        }
    }

    public String getAccessToken() { return accessToken; }
    public void setAccessToken(String v) { this.accessToken = v; }
    public String getRefreshToken() { return refreshToken; }
    public void setRefreshToken(String v) { this.refreshToken = v; }
    public String getTokenType() { return tokenType; }
    public void setTokenType(String v) { this.tokenType = v; }
    public UserResponse getUser() { return user; }
    public void setUser(UserResponse v) { this.user = v; }
}
