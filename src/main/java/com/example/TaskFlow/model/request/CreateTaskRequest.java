package com.example.TaskFlow.model.request;

import com.example.TaskFlow.enums.TaskPriority;
import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.annotation.JsonNaming;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
public class CreateTaskRequest {

    @NotNull(message = "Task title cannot be null")
    private String title;
    private String description;
    @NotNull(message = "Task priority cannot be null")
    private TaskPriority priority;
    @NotNull(message = "Task assignee id cannot be null")
    public UUID assigneeId;
    @NotNull(message = "Task due date cannot be null")
    public LocalDate dueDate;

}
