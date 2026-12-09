package com.example.ToDo.domain.model;

import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

public class Task {
    private UUID id;
    private String title;
    private String description;
    private StatusTask status;
    private LocalDateTime createdAt;

    public Task(String title, String description, StatusTask status) {
        this.id = UUID.randomUUID();
        setTitle(title);
        setDescription(description);
        setStatus(status);
        this.createdAt = LocalDateTime.now();
    }

    private Task(UUID id, String title, String description, StatusTask status, LocalDateTime createdAt) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.status = status;
        this.createdAt = createdAt;
    }

    public static Task restore(UUID id, String title, String description, StatusTask status, LocalDateTime createdAt) {
        return new Task(id, title, description, status, createdAt);
    }

    public UUID getId() {
        return this.id;
    }

    public String getTitle() {
        return title;
    }

    private void setTitle(String title) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Title must not be null or blank");
        }

        this.title = title.trim();
    }

    public String getDescription() {
        return this.description;
    }

    private void setDescription(String description) {
        this.description = description;
    }

    public StatusTask getStatus() {
        return this.status;
    }

    private void setStatus(StatusTask status) {
        if (status == null) {
            throw new IllegalArgumentException("Status must not be null");
        }
        
        this.status = status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void complete() {
        setStatus(StatusTask.COMPLETED);
    }

    public void updateStatus(StatusTask status) {
        setStatus(status);
    }

    public void rename(String newTitle) {
        setTitle(newTitle);
    }
    
    public void changeDescription(String newDescription) {
        setDescription(newDescription);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Task task = (Task) o;
        return Objects.equals(id, task.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
