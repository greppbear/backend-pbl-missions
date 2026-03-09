package starter.model;

import starter.dto.order.OrderLineResponse;

import java.util.List;

public record Order(Long orderId, int totalPrice, List<OrderLineResponse> orderItems) {
}
