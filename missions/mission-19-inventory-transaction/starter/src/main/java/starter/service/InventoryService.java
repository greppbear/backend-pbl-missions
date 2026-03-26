package starter.service;

import starter.dto.inventory.CreateOrderRequest;
import starter.dto.inventory.CreateProductRequest;
import starter.model.Product;
import starter.repository.InventoryRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class InventoryService {
    private final InventoryRepository inventoryRepository;

    public InventoryService(InventoryRepository inventoryRepository) {
        this.inventoryRepository = inventoryRepository;
    }

    public ResponseEntity<?> createProduct(CreateProductRequest request) {
        if (request == null || request.name() == null || request.name().isBlank() || request.stock() < 0) {
            return ResponseEntity.badRequest().body(Map.of("code", "BAD_REQUEST", "timestamp", Instant.now().toString()));
        }
        Product product = inventoryRepository.saveProduct(request.name().trim(), request.stock());
        return ResponseEntity.status(HttpStatus.CREATED).body(product);
    }

    public ResponseEntity<?> createOrder(CreateOrderRequest request) {
        if (request == null || request.items() == null || request.items().isEmpty()) {
            return ResponseEntity.badRequest().body(Map.of("code", "BAD_REQUEST", "timestamp", Instant.now().toString()));
        }

        List<Product> updates = new ArrayList<>();
        for (CreateOrderRequest.OrderItem item : request.items()) {
            if (item.quantity() < 1) {
                return ResponseEntity.badRequest().body(Map.of("code", "BAD_REQUEST", "timestamp", Instant.now().toString()));
            }
            Product product = inventoryRepository.findProduct(item.productId());
            if (product == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Map.of("code", "NOT_FOUND", "timestamp", Instant.now().toString()));
            }
            if (product.stock() < item.quantity()) {
                return ResponseEntity.status(HttpStatus.CONFLICT)
                        .body(Map.of("code", "OUT_OF_STOCK", "timestamp", Instant.now().toString()));
            }
            updates.add(product.decrease(item.quantity()));
        }

        for (Product updated : updates) {
            inventoryRepository.updateProduct(updated);
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(Map.of("ordered", request.items().size()));
    }
}
