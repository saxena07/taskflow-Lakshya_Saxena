package com.example.TaskFlow.util;

import com.example.TaskFlow.entity.User;

public class UserUtil {

    public static void validateActiveUser(final User user) {
        if(!user.getIsActive()) {
            throw new RuntimeException("User doesn't exist anymore in system: " + user.getEmail());
        }
    }
}
