package starter.service;

import starter.dto.product.CreateProductRequest;
import starter.repository.ProductRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Map;

@Service
public class ProductService {
    @SuppressWarnings("unused")
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public ResponseEntity<?> createProduct(CreateProductRequest request) {
        if (request == null || request.name() == null || request.name().isBlank() || request.price() <= 0) {
            return ResponseEntity.badRequest().body(Map.of("code", "BAD_REQUEST", "timestamp", Instant.now().toString()));
        }
        return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED).body(Map.of(
                "code", "NOT_IMPLEMENTED",
                "message", "TODO: 상품 생성과 201 응답을 구현하세요.",
                "timestamp", Instant.now().toString()
        ));
    }
}
