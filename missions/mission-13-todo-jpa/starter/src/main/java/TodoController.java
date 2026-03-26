package starter;

import starter.dto.todo.CreateTodoRequest;
import starter.service.TodoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/todos")
public class TodoController {
    private final TodoService todoService;

    public TodoController(TodoService todoService) {
        this.todoService = todoService;
    }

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
