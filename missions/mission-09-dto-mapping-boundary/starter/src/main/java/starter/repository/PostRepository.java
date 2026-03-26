package starter.repository;

import org.springframework.stereotype.Repository;
import starter.model.Post;

import java.time.Instant;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Repository
public class PostRepository {
    private final Map<Long, Post> store = new LinkedHashMap<>();

    public PostRepository() {
        store.put(1L, new Post(
                1L,
                "DTO boundary intro",
                "Entity should not leak into API responses.",
                "alice",
                "alice@example.com",
                "internal-only",
                Instant.parse("2026-03-25T09:00:00Z")
        ));
        store.put(2L, new Post(
                2L,
                "List and detail are different",
                "Summary and detail have different contracts.",
                "bob",
                "bob@example.com",
                "draft-review",
                Instant.parse("2026-03-25T10:30:00Z")
        ));
    }

    public List<Post> findAll() {
        return List.copyOf(store.values());
    }

    public Post findById(Long id) {
        return store.get(id);
    }
}
