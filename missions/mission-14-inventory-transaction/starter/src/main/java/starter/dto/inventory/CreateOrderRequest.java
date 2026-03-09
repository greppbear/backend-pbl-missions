package starter.dto.inventory;

import java.util.List;

public record CreateOrderRequest(List<OrderItem> items) {
    public record OrderItem(Long productId, int quantity) {
    }
}
