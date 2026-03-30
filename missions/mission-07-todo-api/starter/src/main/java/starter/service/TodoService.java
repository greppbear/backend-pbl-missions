package starter.service;

import starter.dto.common.ErrorResponse;
import starter.dto.todo.CreateTodoRequest;
import starter.repository.TodoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
public class TodoService {
    @SuppressWarnings("unused")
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
        return notImplemented("TODO: 생성 요청을 처리하고 201 응답을 반환하세요.");
    }

    public ResponseEntity<?> get(Long id) {
        return notImplemented("TODO: ID로 TODO를 조회하고 없으면 404를 반환하세요.");
    }

    public ResponseEntity<?> list() {
        return notImplemented("TODO: 저장된 TODO 목록을 응답 DTO로 변환해 반환하세요.");
    }

    public ResponseEntity<?> complete(Long id) {
        return notImplemented("TODO: 완료 처리와 409 재완료 규칙을 구현하세요.");
    }

    private ResponseEntity<ErrorResponse> badRequest(String message) {
        return ResponseEntity.badRequest().body(new ErrorResponse("BAD_REQUEST", message, Instant.now()));
    }

    private ResponseEntity<ErrorResponse> notImplemented(String message) {
        return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED)
                .body(new ErrorResponse("NOT_IMPLEMENTED", message, Instant.now()));
    }
}
