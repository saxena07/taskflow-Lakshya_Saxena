package com.example.TaskFlow.mapper;

import com.example.TaskFlow.entity.Task;
import com.example.TaskFlow.model.response.TaskResponse;
import com.example.TaskFlow.model.response.TasksResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TaskMapper {

    @Autowired
    private AuthMapper authMapper;

    @Autowired
    private ProjectMapper projectMapper;

    public TaskResponse mapToTaskResponse(final Task task) {
        return TaskResponse.builder().id(task.getId()).createdAt(task.getCreatedAt())
                .updatedAt(task.getUpdatedAt()).isActive(task.getIsActive())
                .title(task.getTitle()).description(task.getDescription())
                .assignee(authMapper.mapToUserAuthResponse(task.getAssignee()))
                .taskCreator(authMapper.mapToUserAuthResponse(task.getTaskCreator()))
                .priority(task.getPriority()).status(task.getStatus())
                .dueDate(task.getDueDate().toString())
                .project(projectMapper.mapToProjectResponse(task.getProject())).build();
    }

    public TasksResponse mapToTasksResponse(final Task task) {
        return TasksResponse.builder()
                .id(task.getId())
                .title(task.getTitle())
                .description(task.getDescription())
                .status(task.getStatus())
                .priority(task.getPriority())
                .createdAt(task.getCreatedAt())
                .updatedAt(task.getUpdatedAt())
                .assignee(task.getAssignee().getId())
                .taskCreator(task.getTaskCreator().getId())
                .project(task.getProject().getId())
                .isActive(task.getIsActive())
                .dueDate(task.getDueDate().toString())
                .build();
    }
}
