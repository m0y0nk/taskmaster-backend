package com.example.taskmaster_backend.service.kafka;

import com.example.taskmaster_backend.dto.TaskEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TaskProducer {

    private final KafkaTemplate<String, TaskEvent> kafkaTemplate;
    private static final String TOPIC = "task-updates";

    public void sendTaskCreatedEvent(TaskEvent event) {
        System.out.println("📢 [Kafka Producer] Publishing event: " + event.getTaskTitle());
        kafkaTemplate.send(TOPIC, event);
    }
}