package com.example.TaskFlow.controller;

import com.example.TaskFlow.Constants;
import com.example.TaskFlow.model.request.CreateProjectRequest;
import com.example.TaskFlow.model.request.UpdateProjectRequest;
import com.example.TaskFlow.model.response.ProjectResponse;
import com.example.TaskFlow.model.response.ServiceResponse;
import com.example.TaskFlow.service.IProjectService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/projects")
public class ProjectController {

    @Autowired
    private IProjectService projectService;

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
}
