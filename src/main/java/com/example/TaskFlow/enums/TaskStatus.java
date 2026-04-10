package com.example.TaskFlow.enums;

public enum TaskStatus {
    TODO,
    IN_PROGRESS,
    DONE;

    public static TaskStatus from(String value) {
        try {
            return TaskStatus.valueOf(value.toUpperCase());
        } catch (Exception e) {
            throw new IllegalArgumentException(
                    "Invalid task status: " + value
            );
        }
    }
}
