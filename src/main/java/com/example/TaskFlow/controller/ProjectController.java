package com.example.TaskFlow.controller;

import com.example.TaskFlow.Constants;
import com.example.TaskFlow.model.request.CreateProjectRequest;
import com.example.TaskFlow.model.response.CreateProjectResponse;
import com.example.TaskFlow.model.response.ServiceResponse;
import com.example.TaskFlow.service.IProjectService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/projects")
public class ProjectController {

    @Autowired
    private IProjectService projectService;

    @PostMapping("/")
    public ServiceResponse<CreateProjectResponse> register(@Valid @RequestBody final CreateProjectRequest createProjectRequest) {
        CreateProjectResponse createProjectResponse = projectService.createProject(createProjectRequest);
        return new ServiceResponse<>(createProjectResponse, Constants.USER_REGISTERED);
    }


}
