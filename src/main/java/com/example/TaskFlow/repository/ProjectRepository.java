package com.example.TaskFlow.repository;

import com.example.TaskFlow.entity.Project;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface ProjectRepository extends JpaRepository<Project, UUID>, JpaSpecificationExecutor<Project> {

    @Query(value = "SELECT DISTINCT * FROM projects p WHERE p.owner_id = :id or p.id in (Select t.project_id from tasks t where t.assignee_id = :id)", nativeQuery = true)
    List<Project> getProjectsByUserId(UUID id);

    @Query(value = "SELECT DISTINCT * FROM projects p WHERE p.id = :projectId", nativeQuery = true)
    List<Project> getProjectsByProjectId(UUID projectId);
}
