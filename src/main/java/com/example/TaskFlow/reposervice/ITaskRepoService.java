package com.example.TaskFlow.reposervice;

import com.example.TaskFlow.entity.Task;
import org.springframework.data.jpa.domain.Specification;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ITaskRepoService {

    Task createTask(final Task task);

    List<Task> getTasks(Specification<Task> spec);

    Optional<Task> getTaskById(UUID id);

    List<Task> getTasksByProjectId(UUID id);

    void deleteTask(Task task);
}
