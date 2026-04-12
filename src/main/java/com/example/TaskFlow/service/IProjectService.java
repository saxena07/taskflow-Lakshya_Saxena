package com.example.TaskFlow.service;

import com.example.TaskFlow.model.request.CreateProjectRequest;
import com.example.TaskFlow.model.request.UpdateProjectRequest;
import com.example.TaskFlow.model.response.ProjectFetchResponse;
import com.example.TaskFlow.model.response.ProjectResponse;
import jakarta.validation.Valid;

import java.util.List;
import java.util.UUID;

public interface IProjectService {

    public ProjectResponse createProject(@Valid final CreateProjectRequest createProjectRequest);

    public ProjectResponse updateProject(UUID id, UpdateProjectRequest updateProjectRequest);

    void deleteProject(final UUID id);

    List<ProjectResponse> getProjects();

    ProjectFetchResponse getProjectById(UUID id);
}
