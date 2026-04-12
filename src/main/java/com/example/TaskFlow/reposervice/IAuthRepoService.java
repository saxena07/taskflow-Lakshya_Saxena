package com.example.TaskFlow.reposervice;

import com.example.TaskFlow.entity.User;

import java.util.Optional;
import java.util.UUID;

public interface IAuthRepoService {

    public User registerUser(final User user);

    public Optional<User> getUserByEmail(final String email);

    public Optional<User> getUserById(final UUID id);
}
