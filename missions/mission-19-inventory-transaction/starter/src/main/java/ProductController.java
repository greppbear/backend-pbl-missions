package starter;

import lombok.RequiredArgsConstructor;
import starter.dto.inventory.CreateProductRequest;
import starter.service.InventoryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {
    private final InventoryService inventoryService;

    @PostMapping
    public ResponseEntity<?> createProduct(@RequestBody(required = false) CreateProductRequest request) {
        return inventoryService.createProduct(request);
    }
}
