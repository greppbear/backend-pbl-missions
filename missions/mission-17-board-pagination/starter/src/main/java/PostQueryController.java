package starter;

import lombok.RequiredArgsConstructor;
import starter.service.PostQueryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/posts")
@RequiredArgsConstructor
public class PostQueryController {
    private final PostQueryService postQueryService;

    @GetMapping
    public ResponseEntity<?> list(@RequestParam(defaultValue = "0") int page,
                                  @RequestParam(defaultValue = "10") int size,
                                  @RequestParam(defaultValue = "createdAt,desc") String sort) {
        return postQueryService.list(page, size, sort);
    }
}
