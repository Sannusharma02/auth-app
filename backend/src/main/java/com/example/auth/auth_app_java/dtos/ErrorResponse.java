package com.example.auth.auth_app_java.dtos;

import org.springframework.http.HttpStatus;

public record ErrorResponse(
        String message,
        String status,
        int statusCode
) {
}
