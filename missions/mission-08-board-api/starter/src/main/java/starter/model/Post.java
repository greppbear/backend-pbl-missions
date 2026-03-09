package starter.model;

import java.time.Instant;

public record Post(Long id, String title, String content, Instant createdAt, Instant updatedAt) {
}
