package com.example.TaskFlow.reposervice.impl;

import com.example.TaskFlow.entity.Project;
import com.example.TaskFlow.reposervice.IProjectRepoService;
import com.example.TaskFlow.repository.ProjectRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class ProjectRepoService implements IProjectRepoService {

    @Autowired
    private ProjectRepository projectRepository;

    @Override
    public Project createProject(final Project project) {
        try {
            return projectRepository.save(project);
        } catch (IllegalArgumentException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public Optional<Project> getProjectById(final UUID id) {
        try {
            return projectRepository.findById(id);
        } catch (IllegalArgumentException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public void deleteProject(Project project) {
        try {
            projectRepository.delete(project);
        } catch (IllegalArgumentException e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<Project> getProjectsByUserId(UUID id) {
        try {
            return projectRepository.getProjectsByUserId(id);
        } catch (IllegalArgumentException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public List<Project> getProjectsByProjectId(UUID projectId) {
        try {
            return projectRepository.getProjectsByProjectId(projectId);
        } catch (IllegalArgumentException e) {
            e.printStackTrace();
        }
        return null;
    }
}
