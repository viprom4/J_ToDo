package com.example.ToDo.domain.service;


import java.util.UUID;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import com.example.ToDo.domain.exception.TaskNotFoundException;
import com.example.ToDo.domain.model.StatusTask;
import com.example.ToDo.domain.model.Task;
import com.example.ToDo.domain.repository.TaskRepository;
import org.springframework.transaction.annotation.Transactional;

@Service
public class TaskServiceImpl implements TaskService {
    private final TaskRepository taskRepository;

    public TaskServiceImpl(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    @Override
    @Transactional
    public Task createTask(String title, String description, StatusTask status) {
        Task newTask = new Task(title, description, status);

        return taskRepository.save(newTask);
    }

    @Override 
    @Transactional(readOnly = true)
    public Task getTask(UUID id) {
        return findTaskOrThrow(id);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Task> getTasks(StatusTask status, int page, int size) {
        Sort sort = Sort.by(Sort.Direction.DESC, "createdAt").and(Sort.by(Sort.Direction.DESC, "id"));
        Pageable pageable = PageRequest.of(page, size, sort);
        
        return taskRepository.findAll(status, pageable);
    }

    @Override 
    @Transactional
    public Task updateTask(UUID id, String title, String description) {
        Task editTask = findTaskOrThrow(id);

        if (title != null) editTask.rename(title);
        if (description != null) editTask.changeDescription(description);

        return taskRepository.save(editTask);
    }

    @Override
    @Transactional
    public Task updateStatusTask(UUID id, StatusTask status) {
        Task editTask = findTaskOrThrow(id);
        editTask.updateStatus(status);

        return taskRepository.save(editTask);
    }

    @Override
    @Transactional
    public void deleteTask(UUID id) {
        Task validTask = findTaskOrThrow(id);

        taskRepository.deleteById(validTask.getId());
    }

    private Task findTaskOrThrow(UUID id) {
        return taskRepository.findById(id).orElseThrow(() -> new TaskNotFoundException(id));
    }
}
