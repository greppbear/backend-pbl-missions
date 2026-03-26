package starter.service;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import starter.exception.PostNotFoundException;
import starter.model.Post;
import starter.repository.PostRepository;

@Service
public class PostQueryService {
    private final PostRepository postRepository;

    public PostQueryService(PostRepository postRepository) {
        this.postRepository = postRepository;
    }

    public ResponseEntity<?> get(Long id) {
        Post post = postRepository.findById(id);
        if (post == null) {
            throw new PostNotFoundException();
        }
        return ResponseEntity.ok(post);
    }
}
