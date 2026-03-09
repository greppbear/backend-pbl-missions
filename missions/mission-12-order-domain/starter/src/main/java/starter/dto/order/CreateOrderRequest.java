package starter.dto.order;

import java.util.List;

public record CreateOrderRequest(List<OrderItem> orderItems) {
    public record OrderItem(Long productId, int quantity) {
    }
}
