package com.example.TaskFlow.enums;

public enum TaskPriority {
    LOW,
    MEDIUM,
    HIGH;

    public static TaskPriority from(String value) {
        try {
            return TaskPriority.valueOf(value.toUpperCase());
        } catch (Exception e) {
            throw new IllegalArgumentException(
                    "Invalid task status: " + value
            );
        }
    }
}
