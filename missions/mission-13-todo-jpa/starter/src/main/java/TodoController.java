package starter;

import lombok.RequiredArgsConstructor;
import starter.dto.todo.CreateTodoRequest;
import starter.service.TodoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/todos")
@RequiredArgsConstructor
public class TodoController {
    private final TodoService todoService;

    @PostMapping
    public ResponseEntity<?> create(@RequestBody(required = false) CreateTodoRequest request) {
        return todoService.create(request);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> get(@PathVariable Long id) {
        return todoService.get(id);
    }

    @GetMapping
    public ResponseEntity<?> list() {
        return todoService.list();
    }

    @PatchMapping("/{id}/complete")
    public ResponseEntity<?> complete(@PathVariable Long id) {
        return todoService.complete(id);
    }
}
