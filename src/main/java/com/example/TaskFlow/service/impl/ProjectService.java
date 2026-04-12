package com.example.TaskFlow.service.impl;

import com.example.TaskFlow.entity.Project;
import com.example.TaskFlow.entity.User;
import com.example.TaskFlow.model.request.CreateProjectRequest;
import com.example.TaskFlow.model.request.UpdateProjectRequest;
import com.example.TaskFlow.model.response.ProjectResponse;
import com.example.TaskFlow.reposervice.IAuthRepoService;
import com.example.TaskFlow.reposervice.IProjectRepoService;
import com.example.TaskFlow.service.IProjectService;
import com.example.TaskFlow.util.JwtUtil;
import com.example.TaskFlow.util.ProjectUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.Objects;
import java.util.UUID;

@Service
public class ProjectService implements IProjectService {

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private IProjectRepoService projectRepoService;

    @Autowired
    private IAuthRepoService authRepoService;

    @Override
    public ProjectResponse createProject(final CreateProjectRequest createProjectRequest) {
        User currentUser = getCurrentUser();
        Project project = Project.builder().name(createProjectRequest.getName()).description(createProjectRequest.getDescription()).owner(currentUser).build();
        project = projectRepoService.createProject(project);
        return ProjectResponse.builder().id(project.getId()).description(project.getDescription()).name(project.getName()).ownerId(project.getOwner().getId()).build();
    }

    @Override
    public ProjectResponse updateProject(UUID id, UpdateProjectRequest updateProjectRequest) {
        Project project = projectRepoService.getProjectById(id).orElseThrow(() -> new RuntimeException("Project not found with id: " + id));
        ProjectUtil.validateProject(project, getCurrentUser());
        if(Objects.nonNull(updateProjectRequest.getName())) {
            project.setName(updateProjectRequest.getName());
        }
        if(Objects.nonNull(updateProjectRequest.getDescription())) {
            project.setDescription(updateProjectRequest.getDescription());
        }
        project = projectRepoService.createProject(project);
        return ProjectResponse.builder().id(project.getId()).description(project.getDescription()).name(project.getName()).ownerId(project.getOwner().getId()).build();
    }

    @Override
    public void deleteProject(UUID id) {
        Project project = projectRepoService.getProjectById(id).orElseThrow(() -> new RuntimeException("Project not found with id: " + id));
        ProjectUtil.validateProject(project, getCurrentUser());
        projectRepoService.deleteProject(project);
    }

    private User getCurrentUser() {
        Authentication auth =
                SecurityContextHolder.getContext().getAuthentication();
        String userEmail = auth.getPrincipal().toString();
        return authRepoService
                .getUserByEmail(userEmail).orElseThrow(() -> new RuntimeException("User not found with email: " + userEmail));
    }
}
