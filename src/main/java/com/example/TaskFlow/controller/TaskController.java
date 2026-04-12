package com.example.TaskFlow.controller;

import com.example.TaskFlow.Constants;
import com.example.TaskFlow.model.request.UpdateTaskRequest;
import com.example.TaskFlow.model.response.ServiceResponse;
import com.example.TaskFlow.model.response.TaskResponse;
import com.example.TaskFlow.service.ITaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    @Autowired
    private ITaskService taskService;

    @PatchMapping("/{id}")
    public ServiceResponse<TaskResponse> updateProject(
            @PathVariable UUID id,
            @RequestBody UpdateTaskRequest updateTaskRequest
    ) {
        TaskResponse taskResponse = taskService.updateTask(id, updateTaskRequest);
        return new ServiceResponse<>(taskResponse, Constants.TASK_UPDATED);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ServiceResponse<String>> deleteTask(@PathVariable UUID id) {
        taskService.deleteTask(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT)
                .body(new ServiceResponse<>(null, Constants.TASK_DELETED));
    }


}
