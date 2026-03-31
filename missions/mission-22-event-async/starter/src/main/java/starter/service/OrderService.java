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
        return notImplemented("TODO: 주문 생성과 이벤트 발행 흐름을 구현하세요.");
    }

    public ResponseEntity<?> getOrder(Long id) {
        return notImplemented("TODO: 주문 조회 응답을 구현하세요.");
    }

    private ResponseEntity<?> notImplemented(String message) {
        return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED)
                .body(Map.of("code", "NOT_IMPLEMENTED", "message", message));
    }
}
