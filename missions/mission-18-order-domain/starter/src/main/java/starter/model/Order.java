package starter.model;

import starter.dto.order.OrderLineResponse;

import java.util.List;

public record Order(Long id, int totalPrice, List<OrderLineResponse> orderItems) {
}
