package com.example.TaskFlow.service;

import com.example.TaskFlow.model.request.CreateTaskRequest;
import com.example.TaskFlow.model.request.UpdateTaskRequest;
import com.example.TaskFlow.model.response.TaskResponse;
import com.example.TaskFlow.model.response.TasksResponse;
import jakarta.validation.Valid;

import java.util.List;
import java.util.UUID;

public interface ITaskService {

    TaskResponse createTask(UUID projectId, @Valid final CreateTaskRequest createTaskRequest);

    List<TasksResponse> getTasks(UUID projectId, String taskStatus, UUID assigneeId);

    TaskResponse updateTask(UUID id, UpdateTaskRequest updateTaskRequest);

    void deleteTask(UUID id);
}
