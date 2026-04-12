package com.example.TaskFlow.service;

import com.example.TaskFlow.model.request.CreateProjectRequest;
import com.example.TaskFlow.model.response.CreateProjectResponse;
import jakarta.validation.Valid;

public interface IProjectService {

    public CreateProjectResponse createProject(@Valid final CreateProjectRequest createProjectRequest);
}
