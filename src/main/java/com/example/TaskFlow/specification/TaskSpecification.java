package com.example.TaskFlow.specification;

import com.example.TaskFlow.entity.Task;
import com.example.TaskFlow.enums.TaskStatus;
import org.springframework.data.jpa.domain.Specification;

import java.util.Objects;
import java.util.UUID;

public class TaskSpecification {

    public static Specification<Task> hasProjectId(UUID projectId) {
        return (root, query, cb) ->
                cb.equal(root.get("project").get("id"), projectId);
    }

    public static Specification<Task> hasStatus(String status) {

        return (root, query, cb) ->
                status == null ? null : cb.equal(root.get("status"), status.toUpperCase());
    }

    public static Specification<Task> hasAssignee(UUID assigneeId) {
        return (root, query, cb) ->
                assigneeId == null ? null : cb.equal(root.get("assignee").get("id"), assigneeId);
    }
}
