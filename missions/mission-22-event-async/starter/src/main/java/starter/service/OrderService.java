package starter.service;

import starter.dto.order.CreateOrderRequest;
import starter.model.Order;
import starter.repository.OrderRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class OrderService {
    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public ResponseEntity<?> createOrder(CreateOrderRequest request) {
        if (request == null || request.productName() == null || request.productName().isBlank() || request.quantity() < 1) {
            return ResponseEntity.badRequest().body(Map.of("code", "BAD_REQUEST", "message", "invalid input"));
        }
        Order order = orderRepository.save(request.productName().trim(), request.quantity());
        // TODO: 주문 생성 후 OrderCreatedEvent를 발행하세요.
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(Map.of("id", order.id(), "productName", order.productName(),
                        "quantity", order.quantity(), "status", order.status()));
    }

    public ResponseEntity<?> getOrder(Long id) {
        Order order = orderRepository.findById(id);
        if (order == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("code", "ORDER_NOT_FOUND", "message", "order not found"));
        }
        return ResponseEntity.ok(Map.of("id", order.id(), "productName", order.productName(),
                "quantity", order.quantity(), "status", order.status()));
    }
}
