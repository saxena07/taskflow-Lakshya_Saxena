package com.example.TaskFlow.reposervice;

import com.example.TaskFlow.entity.Project;

import java.util.Optional;
import java.util.UUID;

public interface IProjectRepoService {

    public Project createProject(final Project project);

    Optional<Project> getProjectById(final UUID id);

    void deleteProject(final Project project);
}
