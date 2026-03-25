package starter;

import starter.dto.inventory.CreateProductRequest;
import starter.service.InventoryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/products")
public class ProductController {
    private final InventoryService inventoryService;

    public ProductController(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    @PostMapping
    public ResponseEntity<?> createProduct(@RequestBody(required = false) CreateProductRequest request) {
        return inventoryService.createProduct(request);
    }
}
