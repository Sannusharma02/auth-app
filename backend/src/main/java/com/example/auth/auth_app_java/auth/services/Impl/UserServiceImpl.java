package com.example.auth.auth_app_java.auth.services.Impl;

import com.example.auth.auth_app_java.auth.config.AppConstants;
import com.example.auth.auth_app_java.auth.payload.UserDto;
import com.example.auth.auth_app_java.auth.entities.Role;
import com.example.auth.auth_app_java.auth.enums.Provider;
import com.example.auth.auth_app_java.auth.entities.User;
import com.example.auth.auth_app_java.exceptions.ResourceNotFoundException;
import com.example.auth.auth_app_java.auth.helpers.UserHelper;
import com.example.auth.auth_app_java.auth.repositories.RoleRepository;
import com.example.auth.auth_app_java.auth.repositories.UserRepository;
import com.example.auth.auth_app_java.auth.services.UserService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final ModelMapper modelMapper;
    private final PasswordEncoder passwordEncoder;
    private final RoleRepository roleRepository;

    @Override
    @Transactional
    public UserDto createUser(UserDto userDto) {
        if(userDto.getEmail() == null  || userDto.getEmail().isEmpty()){
            throw new IllegalArgumentException("Email is required");
        }

        if(userRepository.existsByEmail(userDto.getEmail())){
            throw new IllegalArgumentException("User with given email id already exist");
        }

        // if you have extra checks put here
        User user = modelMapper.map(userDto, User.class);
        user.setEnable(userDto.getEnable() == null || userDto.getEnable());
        user.setProvider(userDto.getProvider()!=null ? userDto.getProvider() : Provider.LOCAL);
        if (userDto.getPassword() != null) {
            user.setPassword(passwordEncoder.encode(userDto.getPassword()));
        }

        // role assign here to user
        Role role = roleRepository.findByName("ROLE_" + AppConstants.GUEST_ROLE)
                .orElseThrow(() -> new ResourceNotFoundException("Default role not found"));
        user.getRoles().add(role);

        // to-do
        User savedUser = userRepository.save(user);
        return modelMapper.map(savedUser, UserDto.class);
    }

    @Override
    public UserDto getUserByEmail(String email) {
            return modelMapper.map(userRepository.
                    findByEmail(email)
                    .orElseThrow(()-> new ResourceNotFoundException("User not found with given email id: " + email)), UserDto.class);
    }

    @Override
    @Transactional
    public UserDto updateUser(UserDto userDto, String userId) {
        UUID uId = UserHelper.parseUUID(userId);
        User existingUser = userRepository
                .findById(uId)
                .orElseThrow(()-> new ResourceNotFoundException("User not found with given id"));
        if (userDto.getName() != null && !userDto.getName().equals(existingUser.getName())) existingUser.setName(userDto.getName());
        if (userDto.getImage() != null && !userDto.getImage().equals(existingUser.getImage())) existingUser.setImage(userDto.getImage());
        if (userDto.getProvider() != null)  existingUser.setProvider(userDto.getProvider());
        //tp-do change the password update logic later
        if (userDto.getPassword() != null)  existingUser.setPassword(passwordEncoder.encode(userDto.getPassword()));
        if (userDto.getEnable() != null) existingUser.setEnable(userDto.getEnable());
//        existingUser.setEnable(userDto.isEnable());
        existingUser.setUpdatedAt(Instant.now());
        User updatedUser = userRepository.save(existingUser);
        return modelMapper.map(updatedUser, UserDto.class);
    }

    @Override
    @Transactional
    public void deleteUser(String userId) {
        userRepository.delete(userRepository.findById(UserHelper.parseUUID(userId)).orElseThrow(()-> new ResourceNotFoundException("User not found!!!")));
    }

    @Override
    public UserDto getUserById(String userId) {
        return modelMapper.map(userRepository.findById(UserHelper.parseUUID(userId)).orElseThrow(()-> new ResourceNotFoundException("User doesnt exist")), UserDto.class);
    }

    @Override
    @Transactional
    public Iterable<UserDto> getAllUsers() {
        return userRepository
                .findAll()
                .stream()
                .map(user -> modelMapper.map(user,UserDto.class))
                .toList();
    }
}

