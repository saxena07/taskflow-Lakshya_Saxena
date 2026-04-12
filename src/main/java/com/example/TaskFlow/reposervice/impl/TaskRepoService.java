package com.example.TaskFlow.reposervice.impl;

import com.example.TaskFlow.entity.Task;
import com.example.TaskFlow.reposervice.ITaskRepoService;
import com.example.TaskFlow.repository.TaskRepository;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Log4j2
@Service
public class TaskRepoService implements ITaskRepoService {

    @Autowired
    private TaskRepository taskRepository;

    @Override
    public Task createTask(final Task task) {
        try {
            return taskRepository.save(task);
        } catch (IllegalArgumentException e) {
            log.error("Error occurred while creating task: {}", e.getMessage());
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public List<Task> getTasks(Specification<Task> spec) {
        try {
            return taskRepository.findAll(spec);
        } catch (IllegalArgumentException e) {
            log.error("Error occurred while fetching tasks: {}", e.getMessage());
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public Optional<Task> getTaskById(UUID id) {
        try {
            return taskRepository.findById(id);
        } catch (IllegalArgumentException e) {
            log.error("Error occurred while fetching task by id: {}", e.getMessage());
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public List<Task> getTasksByProjectId(UUID id) {
        try {
            return taskRepository.getTaskByProjectId(id);
        } catch (IllegalArgumentException e) {
            log.error("Error occurred while fetching tasks by project id: {}", e.getMessage());
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public void deleteTask(Task task) {
        try {
            taskRepository.delete(task);
        } catch (IllegalArgumentException e) {
            log.error("Error occurred while deleting task: {}", e.getMessage());
            e.printStackTrace();
        }
    }

}
