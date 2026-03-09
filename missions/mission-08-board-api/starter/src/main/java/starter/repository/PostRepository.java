package starter.repository;

import starter.model.Post;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class PostRepository {
    private final AtomicLong sequence = new AtomicLong(0);
    private final Map<Long, Post> store = new LinkedHashMap<>();

    public Post save(String title, String content) {
        long id = sequence.incrementAndGet();
        Instant now = Instant.now();
        Post post = new Post(id, title, content, now, now);
        store.put(id, post);
        return post;
    }

    public Post findById(Long id) {
        return store.get(id);
    }

    public List<Post> findAll() {
        return List.copyOf(store.values());
    }

    public Post update(Long id, String title, String content) {
        Post old = store.get(id);
        Post updated = new Post(id, title, content, old.createdAt(), Instant.now());
        store.put(id, updated);
        return updated;
    }

    public boolean exists(Long id) {
        return store.containsKey(id);
    }

    public void delete(Long id) {
        store.remove(id);
    }
}
