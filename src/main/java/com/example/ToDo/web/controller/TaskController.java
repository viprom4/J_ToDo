package com.example.ToDo.web.controller;

import java.util.UUID;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.example.ToDo.domain.model.Task;
import com.example.ToDo.domain.service.TaskService;
import com.example.ToDo.web.mapper.WebMapper;
import com.example.ToDo.web.model.TaskRequest;
import com.example.ToDo.web.model.TaskResponse;
import com.example.ToDo.web.model.TaskStatusRequest;
import com.example.ToDo.web.model.TaskUpdateRequest;
import jakarta.validation.Valid;
import com.example.ToDo.domain.model.StatusTask;
import org.springframework.data.domain.Page; 

@RestController 
@RequestMapping("/tasks")
public class TaskController {
    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @PostMapping
    public TaskResponse createTask(@Valid @RequestBody TaskRequest request) {
        Task newTask = taskService.createTask(request.getTitle(), request.getDescription(), request.getStatus());

        return mapToResponse(newTask);
    }

    @GetMapping
    public Page<TaskResponse> getAllTasks(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "20") int size, @RequestParam(required = false) StatusTask status) {
        return taskService.getTasks(status, page, size).map(this::mapToResponse);
    }

    @GetMapping("/{id}")
    public TaskResponse getTaskbyId(@PathVariable UUID id) {
    return mapToResponse(taskService.getTask(id));
    }

    @PatchMapping("/{id}/status")
    public TaskResponse updateStatus(@PathVariable UUID id, @Valid @RequestBody TaskStatusRequest request) {
        return mapToResponse(taskService.updateStatusTask(id, request.getStatus()));
    }

    @PatchMapping("/{id}")
    public TaskResponse updateTask(@PathVariable UUID id, @Valid @RequestBody TaskUpdateRequest request) {
        Task editTask = taskService.updateTask(id, request.getTitle(), request.getDescription());
        
        return mapToResponse(editTask);
    }

    @DeleteMapping("/{id}")
    public void deleteTask(@PathVariable UUID id) {
        taskService.deleteTask(id);
    }

    private TaskResponse mapToResponse(Task task) {
        return WebMapper.toResponse(task);
    }
}
