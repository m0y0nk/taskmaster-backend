package com.example.taskmaster_backend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TaskEvent {
    private String eventType; // e.g., "TASK_CREATED"
    private String email;     // Who to notify
    private String taskTitle; // Task details
    private Long taskId;      // For audit logging
}