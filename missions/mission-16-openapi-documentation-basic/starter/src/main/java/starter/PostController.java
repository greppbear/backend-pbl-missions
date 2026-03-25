package starter;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/posts")
@Tag(name = "posts")
public class PostController {
    @GetMapping("/{id}")
    @Operation(summary = "게시글 조회")
    public ResponseEntity<?> get(@PathVariable Long id) {
        return ResponseEntity.ok(Map.of("id", id, "title", "hello"));
    }
}
