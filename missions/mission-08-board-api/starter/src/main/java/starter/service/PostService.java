package starter.service;

import starter.dto.common.ErrorResponse;
import starter.dto.post.CreatePostRequest;
import starter.dto.post.PostResponse;
import starter.dto.post.UpdatePostRequest;
import starter.model.Post;
import starter.repository.PostRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Comparator;
import java.util.List;

@Service
public class PostService {
    private final PostRepository postRepository;

    public PostService(PostRepository postRepository) {
        this.postRepository = postRepository;
    }

    public ResponseEntity<?> create(CreatePostRequest request) {
        if (request == null || isBlank(request.title()) || isBlank(request.content())) {
            return badRequest("title/content must not be blank");
        }
        Post post = postRepository.save(request.title().trim(), request.content().trim());
        return ResponseEntity.status(HttpStatus.CREATED).body(PostResponse.from(post));
    }

    public ResponseEntity<?> get(Long id) {
        Post post = postRepository.findById(id);
        if (post == null) {
            return notFound("post not found");
        }
        return ResponseEntity.ok(PostResponse.from(post));
    }

    public ResponseEntity<?> list() {
        List<PostResponse> posts = postRepository.findAll().stream()
                .sorted(Comparator.comparing(Post::createdAt).reversed())
                .map(PostResponse::from)
                .toList();
        return ResponseEntity.ok(posts);
    }

    public ResponseEntity<?> update(Long id, UpdatePostRequest request) {
        if (request == null || isBlank(request.title()) || isBlank(request.content())) {
            return badRequest("title/content must not be blank");
        }
        Post post = postRepository.findById(id);
        if (post == null) {
            return notFound("post not found");
        }
        Post updated = postRepository.update(id, request.title().trim(), request.content().trim());
        return ResponseEntity.ok(PostResponse.from(updated));
    }

    public ResponseEntity<?> delete(Long id) {
        if (!postRepository.exists(id)) {
            return notFound("post not found");
        }
        postRepository.delete(id);
        return ResponseEntity.noContent().build();
    }

    private boolean isBlank(String value) {
        return value == null || value.isBlank();
    }

    private ResponseEntity<ErrorResponse> badRequest(String message) {
        return ResponseEntity.badRequest().body(new ErrorResponse("BAD_REQUEST", message, Instant.now()));
    }

    private ResponseEntity<ErrorResponse> notFound(String message) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ErrorResponse("NOT_FOUND", message, Instant.now()));
    }
}
