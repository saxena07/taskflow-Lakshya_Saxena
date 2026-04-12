package com.example.TaskFlow.model.response;

import com.example.TaskFlow.enums.TaskPriority;
import com.example.TaskFlow.enums.TaskStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TaskResponse {

        private UUID id;
        private String title;
        private String description;
        private TaskPriority priority;
        private TaskStatus status;
        private ProjectResponse project;
        private UserAuthResponse assignee;
        private UserAuthResponse taskCreator;
        private String dueDate;
        private Long updatedAt;
        private Long createdAt;
        private boolean isActive;
}
