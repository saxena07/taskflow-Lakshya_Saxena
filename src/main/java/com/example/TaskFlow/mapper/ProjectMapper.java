package com.example.TaskFlow.mapper;

import com.example.TaskFlow.entity.Project;
import com.example.TaskFlow.model.response.ProjectFetchResponse;
import com.example.TaskFlow.model.response.ProjectResponse;
import com.example.TaskFlow.model.response.TasksResponse;
import org.springframework.stereotype.Service;

import java.util.List;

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

    public ProjectFetchResponse mapToProjectFetchResponse(Project project, List<TasksResponse> taskResponses) {
        return ProjectFetchResponse.builder()
                .id(project.getId())
                .description(project.getDescription())
                .name(project.getName())
                .ownerId(project.getOwner().getId())
                .tasks(taskResponses)
                .build();
    }
}
