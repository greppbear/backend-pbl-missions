package starter.model;

public record AuditLog(Long id, String action, Long orderId, String detail, String createdAt) {
}
