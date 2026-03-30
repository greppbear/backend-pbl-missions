package starter.service;

import starter.dto.order.CreateOrderRequest;
import starter.repository.OrderRepository;
import starter.repository.ProductRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Map;

@Service
public class OrderService {
    @SuppressWarnings("unused")
    private final OrderRepository orderRepository;
    @SuppressWarnings("unused")
    private final ProductRepository productRepository;

    public OrderService(OrderRepository orderRepository, ProductRepository productRepository) {
        this.orderRepository = orderRepository;
        this.productRepository = productRepository;
    }

    public ResponseEntity<?> createOrder(CreateOrderRequest request) {
        if (request == null || request.orderItems() == null || request.orderItems().isEmpty()) {
            return ResponseEntity.badRequest().body(Map.of("code", "BAD_REQUEST", "timestamp", Instant.now().toString()));
        }
        return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED).body(Map.of(
                "code", "NOT_IMPLEMENTED",
                "message", "TODO: 주문 생성, 총액 계산, 404 규칙을 구현하세요.",
                "timestamp", Instant.now().toString()
        ));
    }

    public ResponseEntity<?> getOrder(Long id) {
        return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED).body(Map.of(
                "code", "NOT_IMPLEMENTED",
                "message", "TODO: 주문 조회와 404 규칙을 구현하세요.",
                "timestamp", Instant.now().toString()
        ));
    }
}
