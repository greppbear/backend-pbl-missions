package starter.model;

import java.time.Instant;

public record Post(
        Long id,
        String title,
        String content,
        String authorName,
        String authorEmail,
        String internalNote,
        Instant createdAt
) {
}
