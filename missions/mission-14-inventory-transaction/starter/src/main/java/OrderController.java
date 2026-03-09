package starter;

import starter.dto.inventory.CreateOrderRequest;
import starter.service.InventoryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
public class OrderController {
    private final InventoryService inventoryService;

    public OrderController(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    @PostMapping
    public ResponseEntity<?> createOrder(@RequestBody(required = false) CreateOrderRequest request) {
        return inventoryService.createOrder(request);
    }
}
