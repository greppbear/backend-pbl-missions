package starter;

import lombok.RequiredArgsConstructor;
import starter.dto.product.CreateProductRequest;
import starter.service.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {
    private final ProductService productService;

    @PostMapping
    public ResponseEntity<?> createProduct(@RequestBody(required = false) CreateProductRequest request) {
        return productService.createProduct(request);
    }
}
