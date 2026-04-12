package com.example.TaskFlow.mapper;

import com.example.TaskFlow.entity.User;
import com.example.TaskFlow.model.response.UserAuthResponse;
import org.springframework.stereotype.Service;

@Service
public class AuthMapper {


    public UserAuthResponse mapToUserAuthResponse(final User user) {
        return UserAuthResponse.builder()
                .id(user.getId())
                .name(user.getName())
                .email(user.getEmail())
                .createdAt(user.getCreatedAt())
                .build();
    }
}
