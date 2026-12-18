package com.example.auth.auth_app_java.auth.config;

public class AppConstants {

    public static final String[] AUTH_PUBLIC_URLS = {
            "/api/v1/auth/**",
            "/api/v1/dsa/**",
            "/chat",
            "/v3/api-docs/**",
            "/swagger-ui.html",
            "/swagger-ui/**"
    };

    public static final String[] AUTH_ADMIN_URLS = {
            "/api/v1/users/**"
    };

    public static final String[] AUTH_GUEST_URLS = {
            "/api/v1/users/**"
    };

    public static final String SUPER_ADMIN_ROLE = "SUPER_ADMIN";
    public static final String ADMIN_ROLE = "ADMIN";
    public static final String USER_ROLE = "USER";
    public static final String GUEST_ROLE = "GUEST";
}
