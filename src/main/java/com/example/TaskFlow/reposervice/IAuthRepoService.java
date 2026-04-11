package com.example.TaskFlow.reposervice;

import com.example.TaskFlow.entity.User;

import java.util.Optional;

public interface IAuthRepoService {

    public User registerUser(final User user);

    public Optional<User> getUserByEmail(final String email);
}
