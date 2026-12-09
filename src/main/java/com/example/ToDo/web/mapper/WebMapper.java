package com.example.ToDo.web.mapper;

import java.util.Objects;

import com.example.ToDo.domain.model.Task;
import com.example.ToDo.web.model.TaskResponse;

public class WebMapper {
    public static TaskResponse toResponse(Task task) {
        Objects.requireNonNull(task, "Task must not be null");

        TaskResponse taskResponse = new TaskResponse();

        taskResponse.setId(task.getId());
        taskResponse.setTitle(task.getTitle());
        taskResponse.setDescription(task.getDescription());
        taskResponse.setStatus(task.getStatus());
        taskResponse.setCreatedAt(task.getCreatedAt());

        return taskResponse;
    }
}
