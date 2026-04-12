package com.example.TaskFlow.controller;

import com.example.TaskFlow.Constants;
import com.example.TaskFlow.model.request.CreateProjectRequest;
import com.example.TaskFlow.model.request.CreateTaskRequest;
import com.example.TaskFlow.model.request.UpdateProjectRequest;
import com.example.TaskFlow.model.response.*;
import com.example.TaskFlow.service.IProjectService;
import com.example.TaskFlow.service.ITaskService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/projects")
public class ProjectController {

    @Autowired
    private IProjectService projectService;

    @Autowired
    private ITaskService taskService;

    @GetMapping("/")
    public ResponseEntity<ServiceResponse<List<ProjectResponse>>> getProjects() {
        List<ProjectResponse> projectResponses = projectService.getProjects();
        return ResponseEntity.status(HttpStatus.OK)
                .body(new ServiceResponse<>(projectResponses, Constants.PROJECTS_FETCHED));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ServiceResponse<ProjectFetchResponse>> getProjectById(@PathVariable UUID id) {
        ProjectFetchResponse projectFetchResponse = projectService.getProjectById(id);
        return ResponseEntity.status(HttpStatus.OK)
                .body(new ServiceResponse<>(projectFetchResponse, Constants.PROJECT_FETCHED));
    }

    @PostMapping("/")
    public ResponseEntity<ServiceResponse<ProjectResponse>> register(@Valid @RequestBody final CreateProjectRequest createProjectRequest) {
        ProjectResponse projectResponse = projectService.createProject(createProjectRequest);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ServiceResponse<>(projectResponse, Constants.PROJECT_CREATED));
    }

    @PatchMapping("/{id}")
    public ServiceResponse<ProjectResponse> updateProject(
            @PathVariable UUID id,
            @RequestBody UpdateProjectRequest updateProjectRequest
    ) {
        ProjectResponse projectResponse = projectService.updateProject(id, updateProjectRequest);
        return new ServiceResponse<>(projectResponse, Constants.PROJECT_UPDATED);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ServiceResponse<String>> deleteProject(@PathVariable UUID id) {
        projectService.deleteProject(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT)
                .body(new ServiceResponse<>(null, Constants.PROJECT_DELETED));
    }

    @PostMapping("/{id}/tasks")
    public ResponseEntity<ServiceResponse<TaskResponse>> register(@PathVariable UUID id, @Valid @RequestBody final CreateTaskRequest createTaskRequest) {
        TaskResponse taskResponse = taskService.createTask(id, createTaskRequest);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ServiceResponse<>(taskResponse, Constants.TASK_CREATED));
    }

    @GetMapping("/{id}/tasks")
    public ResponseEntity<ServiceResponse<List<TasksResponse>>> register(@PathVariable UUID id,
                                                                         @RequestParam(required = false) String status, @RequestParam(required = false) UUID assignee) {
        List<TasksResponse> taskResponses = taskService.getTasks(id, status, assignee);
        return ResponseEntity.status(HttpStatus.OK)
                .body(new ServiceResponse<>(taskResponses, Constants.TASKS_FETCHED));
    }
}
