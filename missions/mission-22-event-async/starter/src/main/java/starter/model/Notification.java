package starter.model;

public record Notification(Long id, Long orderId, String message, String createdAt) {
}
