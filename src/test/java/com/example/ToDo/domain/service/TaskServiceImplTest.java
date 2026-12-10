package com.example.ToDo.domain.service;

import com.example.ToDo.domain.exception.TaskNotFoundException;
import com.example.ToDo.domain.model.StatusTask;
import com.example.ToDo.domain.model.Task;
import com.example.ToDo.domain.repository.TaskRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("Сервис задач (TaskServiceImpl)")
class TaskServiceImplTest {

    @Mock
    private TaskRepository taskRepository;

    @InjectMocks
    private TaskServiceImpl taskService;

    private UUID taskId;
    private Task sampleTask;

    @BeforeEach
    void setUp() {
        taskId = UUID.randomUUID();
        sampleTask = new Task("Тестовая задача", "Описание", StatusTask.TODO);
    }

    @Test
    @DisplayName("getTask(): должен возвращать задачу, если она существует")
    void shouldReturnTaskWhenExists() {
        when(taskRepository.findById(taskId)).thenReturn(Optional.of(sampleTask));
        Task result = taskService.getTask(taskId);

        assertNotNull(result);
        assertEquals("Тестовая задача", result.getTitle());
        
        verify(taskRepository, times(1)).findById(taskId);
    }

    @Test
    @DisplayName("getTask(): должен выбрасывать TaskNotFoundException, если задачи нет")
    void shouldThrowExceptionWhenTaskNotFound() {
        when(taskRepository.findById(taskId)).thenReturn(Optional.empty());

        TaskNotFoundException exception = assertThrows(TaskNotFoundException.class, () -> {
            taskService.getTask(taskId);
        });

        assertTrue(exception.getMessage().contains(taskId.toString()));
    }

    @Test
    @DisplayName("createTask(): должен создавать задачу и сохранять её в репозиторий")
    void shouldCreateTask() {
        when(taskRepository.save(any(Task.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Task created = taskService.createTask("Новая", "Описание", StatusTask.TODO);

        assertNotNull(created);
        assertEquals("Новая", created.getTitle());
        assertEquals(StatusTask.TODO, created.getStatus());
        
        verify(taskRepository, times(1)).save(any(Task.class));
    }

    @Test
    @DisplayName("updateTask(): должен обновлять только переданные поля (частичное обновление)")
    void shouldUpdateOnlyProvidedFields() {
        when(taskRepository.findById(taskId)).thenReturn(Optional.of(sampleTask));
        when(taskRepository.save(any(Task.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Task updated = taskService.updateTask(taskId, "Обновленный заголовок", null);

        assertEquals("Обновленный заголовок", updated.getTitle());
        assertEquals("Описание", updated.getDescription());
        verify(taskRepository).save(sampleTask);
    }

    @Test
    @DisplayName("updateStatusTask(): должен менять статус задачи")
    void shouldUpdateStatus() {
        when(taskRepository.findById(taskId)).thenReturn(Optional.of(sampleTask));
        when(taskRepository.save(any(Task.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Task updated = taskService.updateStatusTask(taskId, StatusTask.COMPLETED);

        assertEquals(StatusTask.COMPLETED, updated.getStatus());
        verify(taskRepository).save(sampleTask);
    }

    @Test
    @DisplayName("deleteTask(): должен удалять задачу, если она существует")
    void shouldDeleteTask() {
        when(taskRepository.findById(taskId)).thenReturn(Optional.of(sampleTask));

        taskService.deleteTask(taskId);

        verify(taskRepository, times(1)).deleteById(sampleTask.getId());
    }

    @Test
    @DisplayName("deleteTask(): должен кидать исключение, если задачи для удаления нет")
    void shouldThrowExceptionWhenDeletingNonExistentTask() {
        when(taskRepository.findById(taskId)).thenReturn(Optional.empty());

        assertThrows(TaskNotFoundException.class, () -> taskService.deleteTask(taskId));
        
        verify(taskRepository, never()).deleteById(any());
    }
}