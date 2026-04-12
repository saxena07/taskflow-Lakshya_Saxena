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
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

@Log4j2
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
        log.info("Creating project with name: {} for user id: {}", project.getName(), currentUser.getId());
        project = projectRepoService.createProject(project);
        return ProjectResponse.builder().id(project.getId()).description(project.getDescription()).name(project.getName()).ownerId(project.getOwner().getId()).build();
    }

    @Override
    public ProjectResponse updateProject(UUID id, UpdateProjectRequest updateProjectRequest) {
        Project project = projectRepoService.getProjectById(id).orElseThrow(() -> {
            log.error("Project not found with id: {}", id);
            return new EntityNotFoundException("Project not found with id: " + id);
        });
        ProjectUtil.validateProject(project, getCurrentUser());
        if(Objects.nonNull(updateProjectRequest.getName())) {
            project.setName(updateProjectRequest.getName());
        }
        if(Objects.nonNull(updateProjectRequest.getDescription())) {
            project.setDescription(updateProjectRequest.getDescription());
        }
        log.info("Updating project with id: {}", id);
        project = projectRepoService.createProject(project);
        return ProjectResponse.builder().id(project.getId()).description(project.getDescription()).name(project.getName()).ownerId(project.getOwner().getId()).build();
    }

    @Override
    public void deleteProject(UUID id) {
        Project project = projectRepoService.getProjectById(id).orElseThrow(() -> {
            log.error("Project not found with id: {}", id);
            return new EntityNotFoundException("Project not found with id: " + id);
        });
        ProjectUtil.validateProject(project, getCurrentUser());
        log.info("Deleting tasks with project id: {}", id);
        List<Task> tasks = taskRepoService.getTasksByProjectId(id);
        log.info("Deleting project with project id: {}", id);
        if (!tasks.isEmpty()) {
            tasks.forEach(task -> taskRepoService.deleteTask(task));
        }
        projectRepoService.deleteProject(project);
    }

    @Override
    public List<ProjectResponse> getProjects() {
        List<Project> projects = projectRepoService.getProjectsByUserId(getCurrentUser().getId());
        log.info("Fetched projects for user id: {}", getCurrentUser().getId());
        if(Objects.isNull(projects) || projects.isEmpty()) {
            return null;
        }
        return projects.stream().map(project -> projectMapper.mapToProjectResponse(project)).toList();
    }

    @Override
    public ProjectFetchResponse getProjectById(UUID id) {
        Project project = projectRepoService.getProjectById(id).orElseThrow(() -> {
            log.error("Project not found with id: {}", id);
            return new EntityNotFoundException("Project not found with id: " + id);
        });
        List<Task> tasks = taskRepoService.getTasksByProjectId(id);
        log.info("Fetched project with id: {} and tasks count: {}", id, (tasks == null) ? 0 : tasks.size());
        List<TasksResponse> taskResponses = tasks.stream().map(task -> taskMapper.mapToTasksResponse(task)).toList();
        return projectMapper.mapToProjectFetchResponse(project, taskResponses);
    }

    private User getCurrentUser() {
        Authentication auth =
                SecurityContextHolder.getContext().getAuthentication();
        String userEmail = auth.getPrincipal().toString();
        return authRepoService
                .getUserByEmail(userEmail).orElseThrow(() -> {
                    log.error("User not found with email: {}", userEmail);
                    return new EntityNotFoundException("User not found with email: " + userEmail);
                });
    }
}
