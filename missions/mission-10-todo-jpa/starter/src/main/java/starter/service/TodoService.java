package starter.service;

import starter.dto.common.ErrorResponse;
import starter.dto.todo.CreateTodoRequest;
import starter.dto.todo.TodoResponse;
import starter.model.Todo;
import starter.repository.TodoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
public class TodoService {
    private final TodoRepository todoRepository;

    public TodoService(TodoRepository todoRepository) {
        this.todoRepository = todoRepository;
    }

    public ResponseEntity<?> create(CreateTodoRequest request) {
        if (request == null || request.title() == null || request.title().isBlank()) {
            return badRequest("title must not be blank");
        }
        String title = request.title().trim();
        if (title.length() > 100) {
            return badRequest("title length must be 1..100");
        }
        Todo saved = todoRepository.save(title);
        return ResponseEntity.status(HttpStatus.CREATED).body(TodoResponse.from(saved));
    }

    public ResponseEntity<?> get(Long id) {
        Todo todo = todoRepository.findById(id);
        if (todo == null) {
            return notFound("todo not found");
        }
        return ResponseEntity.ok(TodoResponse.from(todo));
    }

    public ResponseEntity<?> list() {
        List<TodoResponse> result = todoRepository.findAll().stream().map(TodoResponse::from).toList();
        return ResponseEntity.ok(result);
    }

    public ResponseEntity<?> complete(Long id) {
        TodoRepository.CompleteResult result = todoRepository.complete(id);
        if (result.status() == TodoRepository.CompleteStatus.NOT_FOUND) {
            return notFound("todo not found");
        }
        if (result.status() == TodoRepository.CompleteStatus.ALREADY_COMPLETED) {
            return conflict("already completed");
        }
        return ResponseEntity.ok(TodoResponse.from(result.todo()));
    }

    private ResponseEntity<ErrorResponse> badRequest(String message) {
        return ResponseEntity.badRequest().body(new ErrorResponse("BAD_REQUEST", message, Instant.now()));
    }

    private ResponseEntity<ErrorResponse> notFound(String message) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ErrorResponse("NOT_FOUND", message, Instant.now()));
    }

    private ResponseEntity<ErrorResponse> conflict(String message) {
        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(new ErrorResponse("CONFLICT", message, Instant.now()));
    }
}
