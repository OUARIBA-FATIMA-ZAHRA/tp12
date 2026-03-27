package com.example.spring_jwt_api.payload;

public class JwtResponse {
    private String accessToken;
    private String tokenType;
    private String username;
    private Long userId;

    public JwtResponse() {
    }

    public JwtResponse(String accessToken, String tokenType, String username, Long userId) {
        this.accessToken = accessToken;
        this.tokenType = tokenType;
        this.username = username;
        this.userId = userId;
    }

    public String getAccessToken() {
        return accessToken;
    }

    public void setAccessToken(String accessToken) {
        this.accessToken = accessToken;
    }

    public String getTokenType() {
        return tokenType;
    }

    public void setTokenType(String tokenType) {
        this.tokenType = tokenType;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }
}