package com.example.TaskFlow.util;

import com.example.TaskFlow.entity.Project;
import com.example.TaskFlow.entity.User;
import com.example.TaskFlow.exception.ForbiddenException;
import lombok.extern.log4j.Log4j2;

@Log4j2
public class ProjectUtil {

    public static void validateProject(final Project project, final User currentUser) {
        if(!project.getOwner().getId().equals(currentUser.getId())) {
            log.error("Project with id: " + project.getId() + " doesn't belong to user: " + currentUser.getEmail());
            throw new ForbiddenException("Project doesn't belong to user: " + currentUser.getEmail());
        }
    }
}
