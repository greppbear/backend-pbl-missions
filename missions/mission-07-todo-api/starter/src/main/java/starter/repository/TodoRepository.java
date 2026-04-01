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

    public Todo markCompleted(Long id) {
        Todo todo = store.get(id);
        Todo updated = new Todo(todo.getId(), todo.getTitle(), true, todo.getCreatedAt());
        store.put(id, updated);
        return updated;
    }
}
