package com.example.TaskFlow.mapper;

import com.example.TaskFlow.entity.Project;
import com.example.TaskFlow.model.response.ProjectResponse;
import org.springframework.stereotype.Service;

@Service
public class ProjectMapper {
    public ProjectResponse mapToProjectResponse(final Project project) {
       return ProjectResponse.builder()
               .id(project.getId())
               .description(project.getDescription())
               .name(project.getName())
               .ownerId(project.getOwner().getId())
               .build();
    }
}
