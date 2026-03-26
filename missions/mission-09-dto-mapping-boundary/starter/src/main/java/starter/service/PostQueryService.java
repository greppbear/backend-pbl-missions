package starter.service;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import starter.dto.post.ErrorResponse;
import starter.dto.post.PostApiView;
import starter.model.Post;
import starter.repository.PostRepository;

import java.time.Instant;
import java.util.Comparator;
import java.util.List;

@Service
public class PostQueryService {
    private final PostRepository postRepository;

    public PostQueryService(PostRepository postRepository) {
        this.postRepository = postRepository;
    }

    public ResponseEntity<?> list() {
        List<PostApiView> posts = postRepository.findAll().stream()
                .sorted(Comparator.comparing(Post::createdAt).reversed())
                .map(PostApiView::from)
                .toList();
        return ResponseEntity.ok(posts);
    }

    public ResponseEntity<?> get(Long id) {
        Post post = postRepository.findById(id);
        if (post == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ErrorResponse("POST_NOT_FOUND", "post not found", Instant.now()));
        }
        return ResponseEntity.ok(PostApiView.from(post));
    }
}
