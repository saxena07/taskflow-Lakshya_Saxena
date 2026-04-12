package com.example.TaskFlow.service.impl;

import com.example.TaskFlow.entity.User;
import com.example.TaskFlow.exception.EntityNotFoundException;
import com.example.TaskFlow.model.request.UserAuthRequest;
import com.example.TaskFlow.model.request.UserLoginRequest;
import com.example.TaskFlow.model.response.UserAuthResponse;
import com.example.TaskFlow.model.response.UserLoginResponse;
import com.example.TaskFlow.reposervice.impl.AuthRepoService;
import com.example.TaskFlow.service.IAuthService;
import com.example.TaskFlow.util.JwtUtil;
import com.example.TaskFlow.util.PasswordUtil;
import com.example.TaskFlow.util.UserUtil;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Log4j2
@Service
public class AuthService implements IAuthService {

    @Autowired
    private AuthRepoService authRepoService;

    @Autowired
    private JwtUtil jwtUtil;

    @Override
    public UserAuthResponse registerUser(final UserAuthRequest userRequest) {
        User user = User.builder()
                .name(userRequest.getName())
                .passwordHash(PasswordUtil.hashPassword(userRequest.getPassword()))
                .email(userRequest.getEmail())
                .build();
        log.info("Registering user with email: {}", user.getEmail());
        user = authRepoService.registerUser(user);
        return UserAuthResponse.builder()
                .id(user.getId())
                .name(user.getName())
                .email(user.getEmail())
                .createdAt(user.getCreatedAt())
                .build();
    }

    @Override
    public UserLoginResponse loginUser(final UserLoginRequest userLoginRequest) {
        User user = authRepoService.getUserByEmail(userLoginRequest.getEmail())
                .orElseThrow(() -> {
                    log.error("User not found with email: {}", userLoginRequest.getEmail());
                    return new EntityNotFoundException("User not found with email: " + userLoginRequest.getEmail());
                });
        UserUtil.validateActiveUser(user);
        Boolean isLoggedIn = PasswordUtil.verifyPassword(userLoginRequest.getPassword(), user.getPasswordHash());
        if (!isLoggedIn) {
            log.error("Failed login attempt for email: {}", userLoginRequest.getEmail());
            throw new SecurityException("Invalid email or password");
        }
        log.info("User logged in successfully with email: {}", userLoginRequest.getEmail());
        String jwtToken = jwtUtil.generateToken(user.getId(), user.getEmail());
        return UserLoginResponse.builder()
                .token(jwtToken)
                .user(UserAuthResponse.builder().id(user.getId()).name(user.getName()).email(user.getEmail()).createdAt(user.getCreatedAt()).build())
                .build();
    }

}
