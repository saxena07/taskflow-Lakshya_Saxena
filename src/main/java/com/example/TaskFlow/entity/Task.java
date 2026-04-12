package com.example.TaskFlow.entity;

import com.example.TaskFlow.enums.TaskPriority;
import com.example.TaskFlow.enums.TaskStatus;
import com.example.TaskFlow.util.DateTimeUtil;
import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@EqualsAndHashCode(callSuper = true)
@Data
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "tasks")
public class Task extends AbstractEntity {

    @Column(name = "title", nullable = false)
    private String title;

    @Column(name = "description")
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private TaskStatus status;

    @Enumerated(EnumType.STRING)
    @Column(name = "priority", nullable = false)
    private TaskPriority priority;

    @Column(name = "updated_at", nullable = false)
    private Long updatedAt;

    @Column(name = "due_date")
    private LocalDate dueDate;

    @JsonBackReference
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "project_id", nullable = false)
    private Project project;

    @JsonBackReference
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "assignee_id", nullable = false)
    private User assignee;

    @JsonBackReference
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "task_creator_id", nullable = false)
    private User taskCreator;

    @PrePersist
    protected void onTaskCreate() {
        this.updatedAt = DateTimeUtil.getCurrentEpochSeconds();
        this.status = TaskStatus.TODO;
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = DateTimeUtil.getCurrentEpochSeconds();
    }
}
