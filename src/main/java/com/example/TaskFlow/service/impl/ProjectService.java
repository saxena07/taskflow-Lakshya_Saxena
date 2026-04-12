package com.example.TaskFlow.service.impl;

import com.example.TaskFlow.entity.Project;
import com.example.TaskFlow.entity.Task;
import com.example.TaskFlow.entity.User;
import com.example.TaskFlow.exception.EntityNotFoundException;
import com.example.TaskFlow.mapper.ProjectMapper;
import com.example.TaskFlow.mapper.TaskMapper;
import com.example.TaskFlow.model.request.CreateProjectRequest;
import com.example.TaskFlow.model.request.UpdateProjectRequest;
import com.example.TaskFlow.model.response.ProjectFetchResponse;
import com.example.TaskFlow.model.response.ProjectResponse;
import com.example.TaskFlow.model.response.TasksResponse;
import com.example.TaskFlow.reposervice.IAuthRepoService;
import com.example.TaskFlow.reposervice.IProjectRepoService;
import com.example.TaskFlow.reposervice.ITaskRepoService;
import com.example.TaskFlow.service.IProjectService;
import com.example.TaskFlow.util.JwtUtil;
import com.example.TaskFlow.util.ProjectUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;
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

    @Autowired
    private ITaskRepoService taskRepoService;

    @Autowired
    private ProjectMapper projectMapper;

    @Autowired
    private TaskMapper taskMapper;

    @Override
    public ProjectResponse createProject(final CreateProjectRequest createProjectRequest) {
        User currentUser = getCurrentUser();
        Project project = Project.builder().name(createProjectRequest.getName()).description(createProjectRequest.getDescription()).owner(currentUser).build();
        project = projectRepoService.createProject(project);
        return ProjectResponse.builder().id(project.getId()).description(project.getDescription()).name(project.getName()).ownerId(project.getOwner().getId()).build();
    }

    @Override
    public ProjectResponse updateProject(UUID id, UpdateProjectRequest updateProjectRequest) {
        Project project = projectRepoService.getProjectById(id).orElseThrow(() -> new EntityNotFoundException("Project not found with id: " + id));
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
        Project project = projectRepoService.getProjectById(id).orElseThrow(() -> new EntityNotFoundException("Project not found with id: " + id));
        ProjectUtil.validateProject(project, getCurrentUser());
        List<Task> tasks = taskRepoService.getTasksByProjectId(id);
        if (!tasks.isEmpty()) {
            tasks.forEach(task -> taskRepoService.deleteTask(task));
        }
        projectRepoService.deleteProject(project);
    }

    @Override
    public List<ProjectResponse> getProjects() {
        List<Project> projects = projectRepoService.getProjectsByUserId(getCurrentUser().getId());
        if(Objects.isNull(projects) || projects.isEmpty()) {
            return null;
        }
        return projects.stream().map(project -> projectMapper.mapToProjectResponse(project)).toList();
    }

    @Override
    public ProjectFetchResponse getProjectById(UUID id) {
        Project project = projectRepoService.getProjectById(id).orElseThrow(() -> new EntityNotFoundException("Project not found with id: " + id));
        List<Task> tasks = taskRepoService.getTasksByProjectId(id);
        List<TasksResponse> taskResponses = tasks.stream().map(task -> taskMapper.mapToTasksResponse(task)).toList();
        return projectMapper.mapToProjectFetchResponse(project, taskResponses);
    }

    private User getCurrentUser() {
        Authentication auth =
                SecurityContextHolder.getContext().getAuthentication();
        String userEmail = auth.getPrincipal().toString();
        return authRepoService
                .getUserByEmail(userEmail).orElseThrow(() -> new EntityNotFoundException("User not found with email: " + userEmail));
    }
}
