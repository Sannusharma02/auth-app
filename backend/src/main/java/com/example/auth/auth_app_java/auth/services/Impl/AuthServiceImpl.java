package com.example.auth.auth_app_java.auth.services.Impl;

import com.example.auth.auth_app_java.auth.payload.UserDto;
import com.example.auth.auth_app_java.auth.repositories.RoleRepository;
import com.example.auth.auth_app_java.auth.services.AuthService;
import com.example.auth.auth_app_java.auth.services.UserService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class AuthServiceImpl<RoleService> implements AuthService {

    private final UserService userService;
    private final RoleRepository roleRepository;

    @Override
    public UserDto registerUser(UserDto userDto) {

        //login
        //verify email
        //verify password length
        //default role
        if (userDto.getPassword() == null || userDto.getPassword().length() < 6) {
            throw new IllegalArgumentException("Password must be at least 6 characters");
        }
        UserDto safeUser = UserDto.builder()
                .email(userDto.getEmail())
                .name(userDto.getName())
                .password(userDto.getPassword())
                .build();

        return userService.createUser(safeUser);
    }
}
