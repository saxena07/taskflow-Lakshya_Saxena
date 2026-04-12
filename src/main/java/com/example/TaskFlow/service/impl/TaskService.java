package com.example.TaskFlow.service.impl;

import com.example.TaskFlow.entity.Project;
import com.example.TaskFlow.entity.Task;
import com.example.TaskFlow.entity.User;
import com.example.TaskFlow.enums.TaskPriority;
import com.example.TaskFlow.enums.TaskStatus;
import com.example.TaskFlow.exception.EntityNotFoundException;
import com.example.TaskFlow.mapper.AuthMapper;
import com.example.TaskFlow.mapper.ProjectMapper;
import com.example.TaskFlow.mapper.TaskMapper;
import com.example.TaskFlow.model.request.CreateTaskRequest;
import com.example.TaskFlow.model.request.UpdateTaskRequest;
import com.example.TaskFlow.model.response.TaskResponse;
import com.example.TaskFlow.model.response.TasksResponse;
import com.example.TaskFlow.reposervice.IAuthRepoService;
import com.example.TaskFlow.reposervice.IProjectRepoService;
import com.example.TaskFlow.reposervice.ITaskRepoService;
import com.example.TaskFlow.service.ITaskService;
import com.example.TaskFlow.specification.TaskSpecification;
import com.example.TaskFlow.util.TaskUtil;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Log4j2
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
                .orElseThrow(() -> {
                    log.error("Assignee not found with id: {}", createTaskRequest.getAssigneeId());
                    return new EntityNotFoundException("Assignee not found with id: " + createTaskRequest.getAssigneeId());
                });
        Project project = projectRepoService.getProjectById(projectId)
                .orElseThrow(() -> {
                    log.error("Project not found with id: {}", projectId);
                    return new EntityNotFoundException("Project not found with id: " + projectId);
                });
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
        log.info("Fetching tasks for project id: {}", projectId);
        List<Task> tasks = taskRepoService.getTasks(spec);
        return tasks.stream().map(task -> taskMapper.mapToTasksResponse(task)).toList();
    }

    @Override
    public TaskResponse updateTask(UUID id, UpdateTaskRequest updateTaskRequest) {
        Task task = taskRepoService.getTaskById(id).orElseThrow(() -> {
            log.error("Task not found with id: {}", id);
            return new EntityNotFoundException("Task not found with id: " + id);
        });
        TaskUtil.validateTask(task, getCurrentUser());
        updateTask(task, updateTaskRequest);
        task = taskRepoService.createTask(task);
        return taskMapper.mapToTaskResponse(task);
    }

    @Override
    public void deleteTask(UUID id) {
        Task task = taskRepoService.getTaskById(id).orElseThrow(() -> {
            log.error("Task not found with id: {}", id);
            return new EntityNotFoundException("Task not found with id: " + id);
        });
        TaskUtil.validateTask(task, getCurrentUser());
        taskRepoService.deleteTask(task);
    }

    private void updateTask(Task task, UpdateTaskRequest updateTaskRequest) {
        if (updateTaskRequest.getTitle() != null) {
            task.setTitle(updateTaskRequest.getTitle());
        }
        if (updateTaskRequest.getDescription() != null) {
            task.setDescription(updateTaskRequest.getDescription());
        }
        if (updateTaskRequest.getPriority() != null) {
            task.setPriority(TaskPriority.from(updateTaskRequest.getPriority()));
        }
        if (updateTaskRequest.getDueDate() != null) {
            task.setDueDate(LocalDate.parse(updateTaskRequest.getDueDate()));
        }
        if (updateTaskRequest.getStatus() != null) {
            task.setStatus(TaskStatus.from(updateTaskRequest.getStatus()));
        }
        if (updateTaskRequest.getAssigneeId() != null) {
            User assignee = authRepoService.getUserById(updateTaskRequest.getAssigneeId())
                    .orElseThrow(() -> {
                        log.error("Assignee not found with email: {}", updateTaskRequest.getAssigneeId());
                        return new EntityNotFoundException("Assignee not found with email: " + updateTaskRequest.getAssigneeId());
                    });
            task.setAssignee(assignee);
        }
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
