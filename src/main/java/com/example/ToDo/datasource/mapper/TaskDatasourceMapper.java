package com.example.ToDo.datasource.mapper;

import java.util.Objects;

import com.example.ToDo.datasource.model.TaskEntity;
import com.example.ToDo.domain.model.Task;

public class TaskDatasourceMapper {
    public static TaskEntity toEntity(Task task) {
        Objects.requireNonNull(task, "Task must not be null");

        TaskEntity taskEntity = new TaskEntity();

        taskEntity.setId(task.getId());
        taskEntity.setTitle(task.getTitle());
        taskEntity.setDescription(task.getDescription());
        taskEntity.setStatus(task.getStatus());
        taskEntity.setCreatedAt(task.getCreatedAt());

        return taskEntity;
    }

    public static Task toDomain(TaskEntity entity) {
        Objects.requireNonNull(entity, "TaskEntity must not be null");

        return Task.restore(
            entity.getId(),
            entity.getTitle(),
            entity.getDescription(),
            entity.getStatus(),
            entity.getCreatedAt()
        );
    }
}
