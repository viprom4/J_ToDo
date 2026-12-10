package com.example.ToDo.domain.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.time.LocalDateTime;
import java.util.UUID;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

@DisplayName("Доменная модель Task")
public class TaskTest {
    class Creation {
        @Test
        @DisplayName("Должен успешно создавать задачу с валидными данными")
        void shouldCreateTaskWithValidData() {
            Task task = new Task("Купить хлеб", "В магазине", StatusTask.TODO);

            assertNotNull(task.getId(), "ID должен быть сгенерирован автоматически");
            assertEquals("Купить хлеб", task.getTitle());
            assertEquals("В магазине", task.getDescription());
            assertEquals(StatusTask.TODO, task.getStatus());
            assertNotNull(task.getCreatedAt(), "Дата создания должна быть установлена");
        }

        @Test
        @DisplayName("Должен обрезать пробелы в начале и конце заголовка (trim)")
        void shouldTrimTitle() {
            Task task = new Task("   Купить хлеб   ", "Описание", StatusTask.TODO);
            assertEquals("Купить хлеб", task.getTitle());
        }

        @Test
        @DisplayName("Должен выбрасывать исключение, если title пустой (null)")
        void shouldThrowExceptionWhenTitleIsNull() {
            IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
                new Task(null, "Описание", StatusTask.TODO);
            });
            assertEquals("Title must not be null or blank", exception.getMessage());
        }

        @Test
        @DisplayName("Должен выбрасывать исключение, если title состоит только из пробелов")
        void shouldThrowExceptionWhenTitleIsBlank() {
            assertThrows(IllegalArgumentException.class, () -> {
                new Task("   ", "Описание", StatusTask.TODO);
            });
        }

        @Test
        @DisplayName("Должен выбрасывать исключение, если status равен null")
        void shouldThrowExceptionWhenStatusIsNull() {
            assertThrows(IllegalArgumentException.class, () -> {
                new Task("Заголовок", "Описание", null);
            });
        }
    }

    @Nested
    @DisplayName("Бизнес-логика (изменение состояния)")
    class BusinessLogic {

        @Test
        @DisplayName("Метод complete() должен менять статус на COMPLETED")
        void shouldCompleteTask() {
            Task task = new Task("Задача", "Описание", StatusTask.IN_PROGRESS);

            task.complete();

            assertEquals(StatusTask.COMPLETED, task.getStatus());
        }

        @Test
        @DisplayName("Метод updateStatus() должен менять статус")
        void shouldUpdateStatus() {
            Task task = new Task("Задача", "Описание", StatusTask.TODO);

            task.updateStatus(StatusTask.IN_PROGRESS);

            assertEquals(StatusTask.IN_PROGRESS, task.getStatus());
        }

        @Test
        @DisplayName("Метод rename() должен менять заголовок")
        void shouldRenameTask() {
            Task task = new Task("Старый заголовок", "Описание", StatusTask.TODO);

            task.rename("Новый заголовок");

            assertEquals("Новый заголовок", task.getTitle());
        }

        @Test
        @DisplayName("Метод rename() должен выбрасывать исключение при пустом новом заголовке")
        void shouldThrowExceptionWhenRenamingToBlank() {
            Task task = new Task("Старый заголовок", "Описание", StatusTask.TODO);

            assertThrows(IllegalArgumentException.class, () -> task.rename("  "));
        }
    }

    @Nested
    @DisplayName("Восстановление из БД (restore)")
    class Restore {

        @Test
        @DisplayName("Метод restore() должен создавать задачу со всеми переданными полями")
        void shouldRestoreTask() {
            UUID id = UUID.randomUUID();
            LocalDateTime createdAt = LocalDateTime.now().minusDays(1);

            Task restored = Task.restore(id, "Из БД", "Описание", StatusTask.COMPLETED, createdAt);

            assertEquals(id, restored.getId());
            assertEquals("Из БД", restored.getTitle());
            assertEquals(StatusTask.COMPLETED, restored.getStatus());
            assertEquals(createdAt, restored.getCreatedAt());
        }

        @Test
        @DisplayName("Метод restore() должен игнорировать пустой title (доверяет БД, но сохраняет как есть)")
        void shouldNotValidateTitleOnRestore() {
            Task restored = Task.restore(UUID.randomUUID(), null, "Описание", StatusTask.TODO, LocalDateTime.now());
            assertNull(restored.getTitle());
        }
    }
}
