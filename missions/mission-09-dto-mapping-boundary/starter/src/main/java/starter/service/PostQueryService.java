package starter.service;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import starter.dto.post.ErrorResponse;
import starter.repository.PostRepository;

import java.time.Instant;

@Service
public class PostQueryService {
    private final PostRepository postRepository;

    public PostQueryService(PostRepository postRepository) {
        this.postRepository = postRepository;
    }

    public ResponseEntity<?> list() {
        return notImplemented("TODO: 목록 조회 시 DTO 경계를 지키도록 구현하세요.");
    }

    public ResponseEntity<?> get(Long id) {
        return notImplemented("TODO: 단건 조회 시 DTO 경계를 지키고 404 규칙을 구현하세요.");
    }

    private ResponseEntity<ErrorResponse> notImplemented(String message) {
        return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED)
                .body(new ErrorResponse("NOT_IMPLEMENTED", message, Instant.now()));
    }
}
