package starter.dto.post;

import starter.model.Post;

import java.time.Instant;

public record PostApiView(
        Long id,
        String title,
        String content,
        String authorName,
        String authorEmail,
        String internalNote,
        Instant createdAt
) {
    public static PostApiView from(Post post) {
        return new PostApiView(
                post.id(),
                post.title(),
                post.content(),
                post.authorName(),
                post.authorEmail(),
                post.internalNote(),
                post.createdAt()
        );
    }
}
