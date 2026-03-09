package starter.dto.order;

public record OrderLineResponse(Long productId, String productName, int unitPrice, int quantity, int linePrice) {
}
