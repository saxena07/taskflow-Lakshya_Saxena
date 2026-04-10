package com.example.TaskFlow.entity;

import com.example.TaskFlow.util.DateTimeUtil;
import jakarta.persistence.*;
import lombok.Data;

import java.io.Serializable;
import java.util.Objects;
import java.util.UUID;

@Data
@MappedSuperclass
public abstract class AbstractEntity implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id")
    private UUID id;

    @Column(name = "created_at", nullable = false)
    private Long createdAt;

    @Column(name = "is_active", nullable = false)
    private Boolean isActive;

    @PrePersist
    protected void onCreate() {
        this.createdAt = DateTimeUtil.getCurrentEpochSeconds();
        if (Objects.isNull(this.isActive)) {
            this.isActive = true;
        }
    }
}

