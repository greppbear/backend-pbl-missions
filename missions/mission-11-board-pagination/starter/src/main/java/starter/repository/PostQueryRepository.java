package starter.repository;

import starter.model.Post;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.IntStream;

@Repository
public class PostQueryRepository {
    public List<Post> findAll() {
        return new ArrayList<>(IntStream.rangeClosed(1, 30)
                .mapToObj(i -> new Post((long) i, "title-" + i, Instant.now().minusSeconds(i * 60L)))
                .toList());
    }
}
