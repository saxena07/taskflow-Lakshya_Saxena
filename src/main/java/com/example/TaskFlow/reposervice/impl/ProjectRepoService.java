package com.example.TaskFlow.reposervice.impl;

import com.example.TaskFlow.entity.Project;
import com.example.TaskFlow.reposervice.IProjectRepoService;
import com.example.TaskFlow.repository.ProjectRepository;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Log4j2
@Service
public class ProjectRepoService implements IProjectRepoService {

    @Autowired
    private ProjectRepository projectRepository;

    @Override
    public Project createProject(final Project project) {
        try {
            return projectRepository.save(project);
        } catch (IllegalArgumentException e) {
            log.error("Error occurred while creating project: {}", e.getMessage());
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public Optional<Project> getProjectById(final UUID id) {
        try {
            return projectRepository.findById(id);
        } catch (IllegalArgumentException e) {
            log.error("Error occurred while fetching project by id: {}", e.getMessage());
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public void deleteProject(Project project) {
        try {
            projectRepository.delete(project);
        } catch (IllegalArgumentException e) {
            log.error("Error occurred while deleting project: {}", e.getMessage());
            e.printStackTrace();
        }
    }

    @Override
    public List<Project> getProjectsByUserId(UUID id) {
        try {
            return projectRepository.getProjectsByUserId(id);
        } catch (IllegalArgumentException e) {
            log.error("Error occurred while fetching projects by user id: {}", e.getMessage());
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public List<Project> getProjectsByProjectId(UUID projectId) {
        try {
            return projectRepository.getProjectsByProjectId(projectId);
        } catch (IllegalArgumentException e) {
            log.error("Error occurred while fetching projects by project id: {}", e.getMessage());
            e.printStackTrace();
        }
        return null;
    }
}
