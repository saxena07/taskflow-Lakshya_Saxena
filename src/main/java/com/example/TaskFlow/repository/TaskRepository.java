package com.example.TaskFlow.repository;

import com.example.TaskFlow.entity.Project;
import com.example.TaskFlow.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface TaskRepository extends JpaRepository<Task, UUID>, JpaSpecificationExecutor<Task> {

    @Query(value = "SELECT * FROM tasks t WHERE t.project_id = :id", nativeQuery = true)
    List<Task> getTaskByProjectId(UUID id);
}
