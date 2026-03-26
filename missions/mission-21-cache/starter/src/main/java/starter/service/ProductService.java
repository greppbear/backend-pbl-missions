package starter.service;

import starter.dto.product.CreateProductRequest;
import starter.dto.product.UpdateProductRequest;
import starter.model.Product;
import starter.repository.ProductRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class ProductService {
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public ResponseEntity<?> createProduct(CreateProductRequest request) {
        if (request == null || request.name() == null || request.name().isBlank() || request.price() < 0) {
            return ResponseEntity.badRequest().body(Map.of("code", "BAD_REQUEST", "message", "invalid input"));
        }
        Product product = productRepository.save(request.name().trim(), request.price());
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(Map.of("id", product.id(), "name", product.name(), "price", product.price()));
    }

    public ResponseEntity<?> getProduct(Long id) {
        Product product = productRepository.findById(id);
        if (product == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("code", "PRODUCT_NOT_FOUND", "message", "product not found"));
        }
        return ResponseEntity.ok(Map.of("id", product.id(), "name", product.name(), "price", product.price()));
    }

    public ResponseEntity<?> updateProduct(Long id, UpdateProductRequest request) {
        if (request == null || request.name() == null || request.name().isBlank() || request.price() < 0) {
            return ResponseEntity.badRequest().body(Map.of("code", "BAD_REQUEST", "message", "invalid input"));
        }
        Product existing = productRepository.findById(id);
        if (existing == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("code", "PRODUCT_NOT_FOUND", "message", "product not found"));
        }
        Product updated = new Product(id, request.name().trim(), request.price());
        productRepository.update(updated);
        return ResponseEntity.ok(Map.of("id", updated.id(), "name", updated.name(), "price", updated.price()));
    }

    public ResponseEntity<?> deleteProduct(Long id) {
        Product existing = productRepository.findById(id);
        if (existing == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("code", "PRODUCT_NOT_FOUND", "message", "product not found"));
        }
        productRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
