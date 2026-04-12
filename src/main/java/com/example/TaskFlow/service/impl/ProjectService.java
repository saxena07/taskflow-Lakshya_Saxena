package com.example.TaskFlow.service.impl;

import com.example.TaskFlow.entity.Project;
import com.example.TaskFlow.entity.User;
import com.example.TaskFlow.model.request.CreateProjectRequest;
import com.example.TaskFlow.model.response.CreateProjectResponse;
import com.example.TaskFlow.reposervice.IAuthRepoService;
import com.example.TaskFlow.reposervice.IProjectRepoService;
import com.example.TaskFlow.service.IProjectService;
import com.example.TaskFlow.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
public class ProjectService implements IProjectService {

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private IProjectRepoService projectRepoService;

    @Autowired
    private IAuthRepoService authRepoService;

    @Override
    public CreateProjectResponse createProject(final CreateProjectRequest createProjectRequest) {
        User currentUser = getCurrentUser();
        Project project = Project.builder().name(createProjectRequest.getName()).description(createProjectRequest.getDescription()).owner(currentUser).build();
        project = projectRepoService.createProject(project);
        return CreateProjectResponse.builder().id(project.getId()).description(project.getDescription()).name(project.getName()).ownerId(project.getOwner().getId()).build();
    }

    private User getCurrentUser() {
        Authentication auth =
                SecurityContextHolder.getContext().getAuthentication();
        String userEmail = auth.getPrincipal().toString();
        return authRepoService
                .getUserByEmail(userEmail).orElseThrow(() -> new RuntimeException("User not found with email: " + userEmail));
    }
}
