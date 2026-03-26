package starter.repository;

import org.springframework.stereotype.Repository;
import starter.model.Post;

import java.util.Map;

@Repository
public class PostRepository {
    private final Map<Long, Post> store = Map.of(1L, new Post(1L, "hello"));

    public Post findById(Long id) {
        return store.get(id);
    }
}
