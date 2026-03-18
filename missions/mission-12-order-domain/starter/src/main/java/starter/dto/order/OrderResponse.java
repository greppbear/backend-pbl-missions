package starter.dto.order;

import starter.model.Order;

import java.util.List;

public record OrderResponse(Long id, int totalPrice, List<OrderLineResponse> orderItems) {
    public static OrderResponse from(Order order) {
        return new OrderResponse(order.id(), order.totalPrice(), order.orderItems());
    }
}
