package starter.service;

import starter.dto.post.PageResponse;
import starter.dto.post.PostResponse;
import starter.model.Post;
import starter.repository.PostQueryRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.Map;

@Service
public class PostQueryService {
    private final PostQueryRepository postQueryRepository;

    public PostQueryService(PostQueryRepository postQueryRepository) {
        this.postQueryRepository = postQueryRepository;
    }

    public ResponseEntity<?> list(int page, int size, String sort) {
        if (page < 0 || size < 1 || size > 50) {
            return ResponseEntity.badRequest().body(Map.of("code", "BAD_REQUEST", "message", "invalid page/size"));
        }
        if (!"createdAt,desc".equals(sort) && !"createdAt,asc".equals(sort)) {
            return ResponseEntity.badRequest().body(Map.of("code", "BAD_REQUEST", "message", "invalid sort"));
        }

        List<Post> sorted = postQueryRepository.findAll();
        sorted.sort("createdAt,desc".equals(sort)
                ? Comparator.comparing(Post::createdAt).reversed()
                : Comparator.comparing(Post::createdAt));

        int from = page * size;
        int to = Math.min(from + size, sorted.size());
        List<PostResponse> content = from >= sorted.size()
                ? List.of()
                : sorted.subList(from, to).stream().map(PostResponse::from).toList();

        return ResponseEntity.ok(new PageResponse(
                content,
                page,
                size,
                sorted.size(),
                (int) Math.ceil((double) sorted.size() / size),
                to < sorted.size()));
    }
}
