package com.example.TaskFlow.reposervice.impl;

import com.example.TaskFlow.entity.Task;
import com.example.TaskFlow.reposervice.ITaskRepoService;
import com.example.TaskFlow.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class TaskRepoService implements ITaskRepoService {

    @Autowired
    private TaskRepository taskRepository;

    @Override
    public Task createTask(final Task task) {
        try {
            return taskRepository.save(task);
        } catch (IllegalArgumentException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public List<Task> getTasks(Specification<Task> spec) {
        return taskRepository.findAll(spec);
    }

    @Override
    public Optional<Task> getTaskById(UUID id) {
        try {
            return taskRepository.findById(id);
        } catch (IllegalArgumentException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public List<Task> getTasksByProjectId(UUID id) {
        try {
            return taskRepository.getTaskByProjectId(id);
        } catch (IllegalArgumentException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public void deleteTask(Task task) {
        try {
            taskRepository.delete(task);
        } catch (IllegalArgumentException e) {
            e.printStackTrace();
        }
    }

}
