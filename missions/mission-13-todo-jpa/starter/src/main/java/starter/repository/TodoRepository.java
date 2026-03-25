package starter.repository;

import starter.model.Todo;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class TodoRepository {
    public enum CompleteStatus {
        NOT_FOUND,
        ALREADY_COMPLETED,
        COMPLETED
    }

    public record CompleteResult(CompleteStatus status, Todo todo) {
    }

    private final AtomicLong sequence = new AtomicLong(0);
    private final Map<Long, Todo> store = new LinkedHashMap<>();

    public Todo save(String title) {
        long id = sequence.incrementAndGet();
        Todo todo = new Todo(id, title, false, Instant.now());
        store.put(id, todo);
        return todo;
    }

    public Todo findById(Long id) {
        return store.get(id);
    }

    public List<Todo> findAll() {
        return List.copyOf(store.values());
    }

    public CompleteResult complete(Long id) {
        Todo todo = store.get(id);
        if (todo == null) {
            return new CompleteResult(CompleteStatus.NOT_FOUND, null);
        }
        if (todo.completed()) {
            return new CompleteResult(CompleteStatus.ALREADY_COMPLETED, todo);
        }
        Todo updated = new Todo(todo.id(), todo.title(), true, todo.createdAt());
        store.put(id, updated);
        return new CompleteResult(CompleteStatus.COMPLETED, updated);
    }
}
