package com.example.ToDo.web.model;

import com.example.ToDo.domain.model.StatusTask;

import jakarta.validation.constraints.NotNull;

public class TaskStatusRequest {
    @NotNull(message = "Status must not be null")
    private StatusTask status;

    public StatusTask getStatus() {
        return status;
    }

    public void setStatus(StatusTask status) {
        this.status = status;
    }
}
