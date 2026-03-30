package starter.service;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import starter.dto.common.ErrorResponse;
import starter.repository.PostRepository;

import java.time.Instant;

@Service
public class PostQueryService {
    private final PostRepository postRepository;

    public PostQueryService(PostRepository postRepository) {
        this.postRepository = postRepository;
    }

    public ResponseEntity<?> get(Long id) {
        return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED)
                .body(new ErrorResponse("NOT_IMPLEMENTED", "TODO: 게시글 조회와 표준 에러 응답을 구현하세요.", Instant.now(), null));
    }
}
