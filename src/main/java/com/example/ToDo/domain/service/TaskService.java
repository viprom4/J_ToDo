package com.example.ToDo.domain.service;

import java.util.UUID;
import org.springframework.data.domain.Page;
import com.example.ToDo.domain.model.StatusTask;
import com.example.ToDo.domain.model.Task;

public interface TaskService {
    Task createTask(String title, String description, StatusTask status);
    Task getTask(UUID id);
    Page<Task> getTasks(StatusTask status, int page, int size);
    Task updateTask(UUID id, String title, String description);
    Task updateStatusTask(UUID id, StatusTask status);
    void deleteTask(UUID id);
}