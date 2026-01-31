package com.example.taskmaster_backend.service;

import com.example.taskmaster_backend.dto.TaskEvent;
import com.example.taskmaster_backend.dto.TaskRequest;
import com.example.taskmaster_backend.enums.TaskPriority;
import com.example.taskmaster_backend.enums.TaskStatus;
import com.example.taskmaster_backend.exception.TaskNotFoundException;
import com.example.taskmaster_backend.model.Task;
import com.example.taskmaster_backend.model.User;
import com.example.taskmaster_backend.repository.TaskRepository;
import com.example.taskmaster_backend.service.kafka.TaskProducer;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository repository;
    private final TaskProducer taskProducer;

    @CacheEvict(value = "tasks", key = "#user.id")
    public Task createTask(TaskRequest request, User user) {
        Task task = Task.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .status(request.getStatus() != null ? request.getStatus() : TaskStatus.TODO)
                .priority(request.getPriority() != null ? request.getPriority() : TaskPriority.MEDIUM)
                .dueDate(request.getDueDate())
                .user(user)
                .build();

        Task savedTask = repository.save(task);

        TaskEvent event = new TaskEvent("TASK_CREATED", user.getEmail(), savedTask.getTitle(), savedTask.getId());
        taskProducer.sendTaskCreatedEvent(event);

        return savedTask;
    }

    public List<Task> getAllTasks(User user) {
        return repository.findByUserId(user.getId());
    }

    public Task getTaskById(Long id, User user) {
        Task task = repository.findById(id)
                .orElseThrow(() -> new TaskNotFoundException("Task not found with id: " + id));

        if (!task.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("Unauthorized access to this task");
        }
        return task;
    }

    @Cacheable(value = "tasks", key = "#user.id")
    public Page<Task> getTasksWithFilters(User user, TaskStatus status, TaskPriority priority, Pageable pageable) {
        return repository.findByUserIdAndFilters(user.getId(), status, priority, pageable);
    }

    @CacheEvict(value = "tasks", key = "#user.id")
    public Task updateTask(Long id, TaskRequest request, User user) {
        Task task = getTaskById(id, user);

        if (request.getTitle() != null) task.setTitle(request.getTitle());
        if (request.getDescription() != null) task.setDescription(request.getDescription());
        if (request.getStatus() != null) task.setStatus(request.getStatus());
        if (request.getPriority() != null) task.setPriority(request.getPriority());
        if (request.getDueDate() != null) task.setDueDate(request.getDueDate());

        return repository.save(task);
    }

    @CacheEvict(value = "tasks", key = "#user.id")
    public void deleteTask(Long id, User user) {
        Task task = getTaskById(id, user);
        repository.delete(task);
    }

    public Map<String, Object> getTaskAnalytics(User user) {
        long total = repository.findByUserId(user.getId()).size();
        long todo = repository.countByUserIdAndStatus(user.getId(), TaskStatus.TODO);
        long inProgress = repository.countByUserIdAndStatus(user.getId(), TaskStatus.IN_PROGRESS);
        long done = repository.countByUserIdAndStatus(user.getId(), TaskStatus.DONE);

        Map<String, Object> analytics = new HashMap<>();
        analytics.put("totalTasks", total);
        analytics.put("todo", todo);
        analytics.put("inProgress", inProgress);
        analytics.put("done", done);
        analytics.put("completionRate", total > 0 ? (double) done / total * 100 : 0);

        return analytics;
    }
}