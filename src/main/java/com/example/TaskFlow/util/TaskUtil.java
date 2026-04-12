package com.example.TaskFlow.util;

import com.example.TaskFlow.entity.Task;
import com.example.TaskFlow.entity.User;
import com.example.TaskFlow.exception.ForbiddenException;
import lombok.extern.java.Log;
import lombok.extern.log4j.Log4j2;

@Log4j2
public class TaskUtil {

    public static void validateTask(Task task, User currentUser) {
        if(!task.getProject().getOwner().getId().equals(currentUser.getId()) && !task.getTaskCreator().getId().equals(currentUser.getId())) {
            log.error("Task with id: {} doesn't belong to user: {}", task.getId(), currentUser.getEmail());
            throw new ForbiddenException("Task doesn't belong to user: " + currentUser.getEmail());
        }
    }
}
