package com.example.taskmaster_backend.dto;

import lombok.Builder;
import lombok.Data;
import java.util.Map;

@Data
@Builder
public class TaskAnalyticsResponse {
    private long totalTasks;
    private Map<String, Long> tasksByStatus;
    private double completionPercentage;
}