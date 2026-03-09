package starter;

import starter.dto.post.CreatePostRequest;
import starter.dto.post.UpdatePostRequest;
import starter.service.PostService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/posts")
public class PostController {
    private final PostService postService;

    public PostController(PostService postService) {
        this.postService = postService;
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody(required = false) CreatePostRequest request) {
        return postService.create(request);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> get(@PathVariable Long id) {
        return postService.get(id);
    }

    @GetMapping
    public ResponseEntity<?> list() {
        return postService.list();
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody(required = false) UpdatePostRequest request) {
        return postService.update(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        return postService.delete(id);
    }
}
