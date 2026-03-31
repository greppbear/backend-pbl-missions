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
        return notImplemented("TODO: 상품 생성과 캐시 흐름을 함께 구현하세요.");
    }

    public ResponseEntity<?> getProduct(Long id) {
        return notImplemented("TODO: 상품 조회에 캐시를 적용하세요.");
    }

    public ResponseEntity<?> updateProduct(Long id, UpdateProductRequest request) {
        return notImplemented("TODO: 수정 시 캐시 무효화까지 구현하세요.");
    }

    public ResponseEntity<?> deleteProduct(Long id) {
        return notImplemented("TODO: 삭제 시 캐시 무효화까지 구현하세요.");
    }

    private ResponseEntity<?> notImplemented(String message) {
        return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED)
                .body(Map.of("code", "NOT_IMPLEMENTED", "message", message));
    }
}
