package com.example.auth.auth_app_java.auth.payload;

public record LoginRequest(
        String email,
        String password
) {
}
