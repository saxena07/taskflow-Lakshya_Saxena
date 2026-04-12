package com.example.TaskFlow.reposervice.impl;

import com.example.TaskFlow.entity.Project;
import com.example.TaskFlow.reposervice.IProjectRepoService;
import com.example.TaskFlow.repository.ProjectRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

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
}
