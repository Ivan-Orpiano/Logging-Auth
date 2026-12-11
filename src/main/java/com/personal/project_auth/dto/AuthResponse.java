package com.personal.project_auth.dto;

import lombok.Data;

@Data
public class AuthResponse {
    private String message;
    private boolean success;
    private String token;
    private String username;
    private String email;

    public AuthResponse(String message, boolean success) {
        this.message = message;
        this.success = success;
    }

    public AuthResponse(String message, boolean success, String token, String username, String email) {
        this.message = message;
        this.success = success;
        this.token = token;
        this.username = username;
        this.email = email;
    }
}
