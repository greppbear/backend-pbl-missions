package starter.service;

import starter.dto.order.CreateOrderRequest;
import starter.dto.order.OrderLineResponse;
import starter.dto.order.OrderResponse;
import starter.model.Order;
import starter.model.Product;
import starter.repository.OrderRepository;
import starter.repository.ProductRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class OrderService {
    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;

    public OrderService(OrderRepository orderRepository, ProductRepository productRepository) {
        this.orderRepository = orderRepository;
        this.productRepository = productRepository;
    }

    public ResponseEntity<?> createOrder(CreateOrderRequest request) {
        if (request == null || request.orderItems() == null || request.orderItems().isEmpty()) {
            return ResponseEntity.badRequest().body(Map.of("code", "BAD_REQUEST", "timestamp", Instant.now().toString()));
        }

        List<OrderLineResponse> lines = new ArrayList<>();
        int totalPrice = 0;
        for (CreateOrderRequest.OrderItem item : request.orderItems()) {
            if (item.quantity() < 1) {
                return ResponseEntity.badRequest().body(Map.of("code", "BAD_REQUEST", "timestamp", Instant.now().toString()));
            }
            Product product = productRepository.findById(item.productId());
            if (product == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Map.of("code", "NOT_FOUND", "timestamp", Instant.now().toString()));
            }
            int linePrice = product.price() * item.quantity();
            totalPrice += linePrice;
            lines.add(new OrderLineResponse(product.id(), product.name(), product.price(), item.quantity(), linePrice));
        }

        Order order = orderRepository.save(totalPrice, lines);
        return ResponseEntity.status(HttpStatus.CREATED).body(OrderResponse.from(order));
    }

    public ResponseEntity<?> getOrder(Long id) {
        Order order = orderRepository.findById(id);
        if (order == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("code", "NOT_FOUND", "timestamp", Instant.now().toString()));
        }
        return ResponseEntity.ok(OrderResponse.from(order));
    }
}
