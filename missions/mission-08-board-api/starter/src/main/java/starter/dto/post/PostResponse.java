package starter.dto.post;

import starter.model.Post;

import java.time.Instant;

public record PostResponse(Long id, String title, String content, Instant createdAt, Instant updatedAt) {
    public static PostResponse from(Post post) {
        return new PostResponse(post.id(), post.title(), post.content(), post.createdAt(), post.updatedAt());
    }
}
