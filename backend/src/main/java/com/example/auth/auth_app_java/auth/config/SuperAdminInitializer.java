package com.example.auth.auth_app_java.auth.config;

import com.example.auth.auth_app_java.auth.entities.Role;
import com.example.auth.auth_app_java.auth.entities.User;
import com.example.auth.auth_app_java.auth.enums.Provider;
import com.example.auth.auth_app_java.auth.repositories.RoleRepository;
import com.example.auth.auth_app_java.auth.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

/**
 * Runs on every startup and makes sure one SUPER ADMIN user exists.
 * The password is NOT stored in code: set it in the SUPER_ADMIN_PASSWORD environment variable.
 */
@Component
@RequiredArgsConstructor
@Slf4j
public class SuperAdminInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    @Value("${app.super-admin.email}")
    private String email;

    @Value("${app.super-admin.name}")
    private String name;

    @Value("${SUPER_ADMIN_PASSWORD}")
    private String password;

    @Override
    @Transactional
    public void run(String... args) {
        // Super admin also gets ADMIN and GUEST so the existing security rules (hasRole ADMIN / GUEST) keep working.
        Set<Role> roles = new HashSet<>();
        for (String roleName : List.of(AppConstants.SUPER_ADMIN_ROLE, AppConstants.ADMIN_ROLE, AppConstants.GUEST_ROLE)) {
            roles.add(getOrCreateRole("ROLE_" + roleName));
        }

        Optional<User> existing = userRepository.findByEmail(email);
        if (existing.isPresent()) {
            // user already exists: make sure it is enabled and has all three roles. Password is not changed.
            User user = existing.get();
            for (Role role : roles) {
                boolean has = user.getRoles().stream().anyMatch(r -> r.getName().equals(role.getName()));
                if (!has) user.getRoles().add(role);
            }
            user.setEnable(true);
            userRepository.save(user);
            log.info("Super admin ready (existing user): {}", email);
            return;
        }

        if (password == null || password.length() < 6) {
            log.warn("Super admin NOT created: set SUPER_ADMIN_PASSWORD (at least 6 characters) and restart.");
            return;
        }

        User user = User.builder()
                .email(email)
                .name(name)
                .password(passwordEncoder.encode(password))
                .enable(true)
                .provider(Provider.LOCAL)
                .roles(roles)
                .build();
        userRepository.save(user);
        log.info("Super admin created: {}", email);
    }

    private Role getOrCreateRole(String roleName) {
        return roleRepository.findByName(roleName)
                .orElseGet(() -> roleRepository.save(Role.builder().name(roleName).build()));
    }
}
