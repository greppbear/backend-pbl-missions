package starter.dto.todo;

import starter.model.Todo;

import java.time.Instant;

public record TodoResponse(Long id, String title, boolean completed, Instant createdAt) {
    public static TodoResponse from(Todo todo) {
        return new TodoResponse(todo.id(), todo.title(), todo.completed(), todo.createdAt());
    }
}
