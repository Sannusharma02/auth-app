package com.example.auth.auth_app_java.auth.config;

import com.example.auth.auth_app_java.auth.entities.RefreshToken;
import com.example.auth.auth_app_java.auth.entities.User;
import com.example.auth.auth_app_java.auth.services.Impl.CookieService;
import com.example.auth.auth_app_java.auth.services.Impl.JwtService;
import com.example.auth.auth_app_java.auth.enums.Provider;
import com.example.auth.auth_app_java.auth.repositories.RefreshTokenRepository;
import com.example.auth.auth_app_java.auth.repositories.UserRepository;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.time.Instant;
import java.util.UUID;

@Component
@Slf4j
@RequiredArgsConstructor
public class Oauth2SuccessHandler implements AuthenticationSuccessHandler {

    private final UserRepository userRepository;
    private final JwtService jwtService;
    private final CookieService cookieService;
    private final RefreshTokenRepository refreshTokenRepository;

    @Value("${app.auth.frontend.success-redirect}")
    private String frontEndSuccessUrl;

    @Value("${app.auth.frontend.failure-redirect}")
    private String frontEndFailureUrl;

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response, Authentication authentication) throws IOException, ServletException {
        log.info("Successful authentication");

        OAuth2User oAuth2User = (OAuth2User) authentication.getPrincipal();

//      identify user

        String regitrationId = "unknown";

        if (authentication instanceof OAuth2AuthenticationToken token) {
            regitrationId = token.getAuthorizedClientRegistrationId();
        }

        log.info("Registration ID: {}", regitrationId);

        User user;
        switch (regitrationId) {
            case "google" -> {
                assert oAuth2User != null;
                String googleId = oAuth2User.getAttributes().getOrDefault("sub", "").toString();
                String email = oAuth2User.getAttributes().getOrDefault("email", "").toString();
                String name = oAuth2User.getAttributes().getOrDefault("name", "").toString();
                String picture = oAuth2User.getAttributes().getOrDefault("picture", "").toString();
                User newUser = User.builder()
                        .email(email)
                        .name(name)
                        .image(picture)
                        .enable(true)
                        .provider(Provider.GOOGLE)
                        .providerId(googleId)
                        .build();

                user = userRepository.findByEmail(email).orElseGet(() -> userRepository.save(newUser));
            }

            case "github" -> {
                String name = oAuth2User.getAttributes().getOrDefault("login", "").toString();
//                String email = oAuth2User.getAttributes().getOrDefault("email", "").toString();
                Object emailAttr = oAuth2User.getAttributes().get("email");
                String login = oAuth2User.getAttributes().getOrDefault("login", "").toString();
                String email = emailAttr != null ? emailAttr.toString() : login + "@github.com";
                String picture = oAuth2User.getAttributes().getOrDefault("avatar_url", "").toString();
                String githubId = oAuth2User.getAttributes().getOrDefault("id", "").toString();
                User newUser = User.builder()
                        .email(email)
                        .name(name)
                        .image(picture)
                        .enable(true)
                        .provider(Provider.GITHUB)
                        .providerId(githubId)
                        .build();

                user = userRepository.findByEmail(email).orElseGet(() -> userRepository.save(newUser));
            }

            default -> {
                throw new RuntimeException("Unknown provider");
            }
        }

//      user --> revoke old provider tokens
//      @Value("${app.auth.frontend.failure-redirect}") String failureRedirect
        if (!user.isEnabled()) {
            response.sendRedirect(frontEndFailureUrl); // use your failure-redirect value
            return;
        }
        String jti = UUID.randomUUID().toString();
        RefreshToken refreshTokenOb = RefreshToken.builder()
                .jti(jti)
                .user(user)
                .revoked(false)
                .createdAt(Instant.now())
                .expiresAt(Instant.now().plusSeconds(jwtService.getRefreshTtlSeconds()))
                .build();

        refreshTokenRepository.save(refreshTokenOb);

        String accessToken = jwtService.generateAccessToken(user);
        String refreshToken = jwtService.generateRefreshToken(user, refreshTokenOb.getJti());
        cookieService.attachRefreshCookie(response, refreshToken, (int) jwtService.getRefreshTtlSeconds());

//        response.getWriter().write("Login Successful");
        response.sendRedirect(frontEndSuccessUrl);
    }


}

