package com.example.TaskFlow.util;

import com.example.TaskFlow.entity.Task;
import com.example.TaskFlow.entity.User;
import com.example.TaskFlow.exception.ForbiddenException;

public class TaskUtil {

    public static void validateTask(Task task, User currentUser) {
        if(!task.getProject().getOwner().getId().equals(currentUser.getId()) && !task.getTaskCreator().getId().equals(currentUser.getId())) {
            throw new ForbiddenException("Task doesn't belong to user: " + currentUser.getEmail());
        }
    }
}
