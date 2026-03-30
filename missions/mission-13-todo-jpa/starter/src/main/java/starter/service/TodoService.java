package starter.service;

import starter.dto.todo.CreateTodoRequest;
import starter.exception.ApiException;
import starter.repository.TodoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class TodoService {
    @SuppressWarnings("unused")
    private final TodoRepository todoRepository;

    public TodoService(TodoRepository todoRepository) {
        this.todoRepository = todoRepository;
    }

    public ResponseEntity<?> create(CreateTodoRequest request) {
        validateTitle(request);
        throw notImplemented("TODO: create TODO를 JPA 엔티티로 저장하고 201 응답을 반환하세요.");
    }

    public ResponseEntity<?> get(Long id) {
        throw notImplemented("TODO: ID로 TODO를 조회하고 없으면 404를 반환하세요.");
    }

    public ResponseEntity<?> list() {
        throw notImplemented("TODO: 저장 순서 기준으로 TODO 목록을 조회하세요.");
    }

    public ResponseEntity<?> complete(Long id) {
        throw notImplemented("TODO: 완료 처리 후 상태를 DB에 반영하고 재완료는 409를 반환하세요.");
    }

    private String validateTitle(CreateTodoRequest request) {
        if (request == null || request.title() == null || request.title().isBlank()) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "BAD_REQUEST", "title must not be blank");
        }
        String title = request.title().trim();
        if (title.length() > 100) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "BAD_REQUEST", "title length must be 1..100");
        }
        return title;
    }

    private ApiException notImplemented(String message) {
        return new ApiException(HttpStatus.NOT_IMPLEMENTED, "NOT_IMPLEMENTED", message);
    }
}
