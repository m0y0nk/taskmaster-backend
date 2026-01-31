package com.example.taskmaster_backend.service.kafka;

import com.example.taskmaster_backend.dto.TaskEvent;
import com.example.taskmaster_backend.service.EmailService;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TaskConsumer {

    private final EmailService emailService;

    // Listener 1: Sends Email
    @KafkaListener(topics = "task-updates", groupId = "email-group")
    public void handleEmailNotification(TaskEvent event) {
        System.out.println("📧 [Kafka Consumer] Sending email for: " + event.getTaskTitle());
        emailService.sendTaskNotification(event.getEmail(), event.getTaskTitle());
    }

    // Listener 2: Audit Logging
    @KafkaListener(topics = "task-updates", groupId = "audit-group")
    public void handleAuditLogging(TaskEvent event) {
        System.out.println("🛡️ [Audit Log] User " + event.getEmail() + " performed " + event.getEventType() + " on Task ID: " + event.getTaskId());
        // In a real app, you would save this to an 'audit_logs' table in Postgres
    }
}