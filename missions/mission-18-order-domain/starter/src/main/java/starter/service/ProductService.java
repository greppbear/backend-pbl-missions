package starter.service;

import starter.dto.product.CreateProductRequest;
import starter.dto.product.ProductResponse;
import starter.model.Product;
import starter.repository.ProductRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Map;

@Service
public class ProductService {
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public ResponseEntity<?> createProduct(CreateProductRequest request) {
        if (request == null || request.name() == null || request.name().isBlank() || request.price() <= 0) {
            return ResponseEntity.badRequest().body(Map.of("code", "BAD_REQUEST", "timestamp", Instant.now().toString()));
        }
        Product product = productRepository.save(request.name().trim(), request.price());
        return ResponseEntity.status(HttpStatus.CREATED).body(ProductResponse.from(product));
    }
}
