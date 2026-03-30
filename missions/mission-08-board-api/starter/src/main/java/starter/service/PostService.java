package starter.service;

import starter.dto.common.ErrorResponse;
import starter.dto.post.CreatePostRequest;
import starter.dto.post.UpdatePostRequest;
import starter.repository.PostRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
public class PostService {
    @SuppressWarnings("unused")
    private final PostRepository postRepository;

    public PostService(PostRepository postRepository) {
        this.postRepository = postRepository;
    }

    public ResponseEntity<?> create(CreatePostRequest request) {
        if (request == null || isBlank(request.title()) || isBlank(request.content())) {
            return badRequest("title/content must not be blank");
        }
        return notImplemented("TODO: 게시글 생성과 201 응답을 구현하세요.");
    }

    public ResponseEntity<?> get(Long id) {
        return notImplemented("TODO: 단건 조회와 404 규칙을 구현하세요.");
    }

    public ResponseEntity<?> list() {
        return notImplemented("TODO: 최신순 목록 조회를 구현하세요.");
    }

    public ResponseEntity<?> update(Long id, UpdatePostRequest request) {
        if (request == null || isBlank(request.title()) || isBlank(request.content())) {
            return badRequest("title/content must not be blank");
        }
        return notImplemented("TODO: 게시글 수정과 404 규칙을 구현하세요.");
    }

    public ResponseEntity<?> delete(Long id) {
        return notImplemented("TODO: 게시글 삭제와 204/404 규칙을 구현하세요.");
    }

    private boolean isBlank(String value) {
        return value == null || value.isBlank();
    }

    private ResponseEntity<ErrorResponse> badRequest(String message) {
        return ResponseEntity.badRequest().body(new ErrorResponse("BAD_REQUEST", message, Instant.now()));
    }

    private ResponseEntity<ErrorResponse> notImplemented(String message) {
        return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED)
                .body(new ErrorResponse("NOT_IMPLEMENTED", message, Instant.now()));
    }
}
