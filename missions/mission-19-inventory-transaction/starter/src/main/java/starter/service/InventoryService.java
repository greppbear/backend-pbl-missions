package starter.service;

import starter.dto.inventory.CreateOrderRequest;
import starter.dto.inventory.CreateProductRequest;
import starter.repository.InventoryRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Map;

@Service
public class InventoryService {
    @SuppressWarnings("unused")
    private final InventoryRepository inventoryRepository;

    public InventoryService(InventoryRepository inventoryRepository) {
        this.inventoryRepository = inventoryRepository;
    }

    public ResponseEntity<?> createProduct(CreateProductRequest request) {
        return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED).body(Map.of(
                "code", "NOT_IMPLEMENTED",
                "message", "TODO: 상품 생성과 재고 저장을 구현하세요.",
                "timestamp", Instant.now().toString()
        ));
    }

    public ResponseEntity<?> createOrder(CreateOrderRequest request) {
        return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED).body(Map.of(
                "code", "NOT_IMPLEMENTED",
                "message", "TODO: 재고 차감, 품절 충돌, 주문 성공 처리를 구현하세요.",
                "timestamp", Instant.now().toString()
        ));
    }
}
