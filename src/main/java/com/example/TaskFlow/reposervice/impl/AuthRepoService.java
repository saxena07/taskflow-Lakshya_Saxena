package com.example.TaskFlow.reposervice.impl;

import com.example.TaskFlow.entity.User;
import com.example.TaskFlow.reposervice.IAuthRepoService;
import com.example.TaskFlow.repository.AuthRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
public class AuthRepoService implements IAuthRepoService {

    @Autowired
    private AuthRepository authRepository;

    @Override
    public User registerUser(User user) {
        try {
            return authRepository.save(user);
        } catch (IllegalArgumentException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public Optional<User> getUserByEmail(final String email) {
        try {
            return authRepository.findByEmail(email);
        } catch (IllegalArgumentException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public Optional<User> getUserById(final UUID id) {
        try {
            return authRepository.findById(id);
        } catch (IllegalArgumentException e) {
            e.printStackTrace();
        }
        return null;
    }


}
