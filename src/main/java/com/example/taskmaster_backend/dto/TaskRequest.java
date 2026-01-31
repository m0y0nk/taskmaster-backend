package com.example.taskmaster_backend.dto;

import com.example.taskmaster_backend.enums.TaskPriority;
import com.example.taskmaster_backend.enums.TaskStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class TaskRequest {
    @NotBlank(message = "Title is mandatory")
    @Size(max = 100)
    private String title;

    @Size(max = 500)
    private String description;
    private TaskStatus status;       // Optional (Defaults to TODO)
    private TaskPriority priority;   // Optional (Defaults to MEDIUM)
    private LocalDateTime dueDate;
}