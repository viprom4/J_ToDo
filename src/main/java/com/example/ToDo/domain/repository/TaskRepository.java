package com.example.ToDo.domain.repository;

import java.util.UUID;
import org.springframework.data.domain.Pageable;
import com.example.ToDo.domain.model.StatusTask;
import com.example.ToDo.domain.model.Task;
import java.util.Optional;
import org.springframework.data.domain.Page;

public interface TaskRepository {
    Task save(Task task);
    Optional<Task> findById(UUID id);
    Page<Task> findAll(StatusTask status, Pageable pageable);
    void deleteById(UUID id);
}
