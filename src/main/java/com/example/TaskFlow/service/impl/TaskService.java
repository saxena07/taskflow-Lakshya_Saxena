package com.example.TaskFlow.service.impl;

import com.example.TaskFlow.entity.Project;
import com.example.TaskFlow.entity.Task;
import com.example.TaskFlow.entity.User;
import com.example.TaskFlow.enums.TaskStatus;
import com.example.TaskFlow.mapper.AuthMapper;
import com.example.TaskFlow.mapper.ProjectMapper;
import com.example.TaskFlow.mapper.TaskMapper;
import com.example.TaskFlow.model.request.CreateTaskRequest;
import com.example.TaskFlow.model.response.TaskResponse;
import com.example.TaskFlow.model.response.TasksResponse;
import com.example.TaskFlow.reposervice.IAuthRepoService;
import com.example.TaskFlow.reposervice.IProjectRepoService;
import com.example.TaskFlow.reposervice.ITaskRepoService;
import com.example.TaskFlow.service.ITaskService;
import com.example.TaskFlow.specification.TaskSpecification;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class TaskService implements ITaskService {

    @Autowired
    private ITaskRepoService taskRepoService;

    @Autowired
    private IAuthRepoService authRepoService;

    @Autowired
    private IProjectRepoService projectRepoService;

    @Autowired
    private AuthMapper authMapper;

    @Autowired
    private ProjectMapper projectMapper;

    @Autowired
    private TaskMapper taskMapper;

    @Override
    public TaskResponse createTask(UUID projectId, final CreateTaskRequest createTaskRequest) {
        User assignee = authRepoService.getUserById(createTaskRequest.getAssigneeId())
                .orElseThrow(() -> new RuntimeException("User not found with email: " + createTaskRequest.getAssigneeId()));
        Project project = projectRepoService.getProjectById(projectId)
                .orElseThrow(() -> new RuntimeException("Project not found with id: " + projectId));
        Task task = Task.builder().title(createTaskRequest.getTitle())
                .description(createTaskRequest.getDescription())
                .priority(createTaskRequest.getPriority())
                .assignee(assignee).dueDate(createTaskRequest.getDueDate())
                .project(project)
                .build();
        task.setTaskCreator(getCurrentUser());
        task = taskRepoService.createTask(task);
        return taskMapper.mapToTaskResponse(task);
    }

    @Override
    public List<TasksResponse> getTasks(UUID projectId, String taskStatus, UUID assigneeId) {
        Specification<Task> spec = Specification
                .where(TaskSpecification.hasProjectId(projectId))
                .and(TaskSpecification.hasStatus(taskStatus))
                .and(TaskSpecification.hasAssignee(assigneeId));
        List<Task> tasks = taskRepoService.getTasks(spec);
        return tasks.stream().map(task -> taskMapper.mapToTasksResponse(task)).toList();
    }

    private User getCurrentUser() {
        Authentication auth =
                SecurityContextHolder.getContext().getAuthentication();
        String userEmail = auth.getPrincipal().toString();
        return authRepoService
                .getUserByEmail(userEmail).orElseThrow(() -> new RuntimeException("User not found with email: " + userEmail));
    }
}
