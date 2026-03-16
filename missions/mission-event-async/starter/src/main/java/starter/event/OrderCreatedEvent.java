package starter.event;

public record OrderCreatedEvent(Long orderId, String productName, int quantity) {
}
