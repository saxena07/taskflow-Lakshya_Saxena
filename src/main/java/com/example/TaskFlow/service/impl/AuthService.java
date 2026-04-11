package com.example.TaskFlow.service.impl;

import com.example.TaskFlow.entity.User;
import com.example.TaskFlow.model.request.UserAuthRequest;
import com.example.TaskFlow.model.request.UserLoginRequest;
import com.example.TaskFlow.model.response.UserAuthResponse;
import com.example.TaskFlow.model.response.UserLoginResponse;
import com.example.TaskFlow.reposervice.impl.AuthRepoService;
import com.example.TaskFlow.service.IAuthService;
import com.example.TaskFlow.util.PasswordUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService implements IAuthService {

    @Autowired
    private AuthRepoService authRepoService;

    @Override
    public UserAuthResponse registerUser(final UserAuthRequest userRequest) {
         User user = User.builder()
                 .name(userRequest.getName())
                 .passwordHash(PasswordUtil.hashPassword(userRequest.getPassword()))
                 .email(userRequest.getEmail())
                 .build();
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
                .orElseThrow(() -> new RuntimeException("User not found with email: " + userLoginRequest.getEmail()));

        if (PasswordUtil.verifyPassword(userLoginRequest.getPassword(), user.getPasswordHash())) {
            // Password is correct, you can generate a token or return user details
            return UserLoginResponse.builder()
                    .token("dummy-token-for-user-" + user.getId())
                    .user(UserAuthResponse.builder()
                            .id(user.getId())
                            .name(user.getName())
                            .email(user.getEmail())
                            .createdAt(user.getCreatedAt())
                            .build())
                    .build();
        } else {
            throw new RuntimeException("Invalid password");
        }
    }

}
