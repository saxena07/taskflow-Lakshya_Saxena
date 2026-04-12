package com.example.TaskFlow.util;

import com.example.TaskFlow.entity.Project;
import com.example.TaskFlow.entity.User;

public class ProjectUtil {

    public static void validateProject(final Project project, final User currentUser) {
        if(!project.getOwner().getId().equals(currentUser.getId())) {
            throw new RuntimeException("Project doesn't belong to user: " + currentUser.getEmail());
        }
    }
}
