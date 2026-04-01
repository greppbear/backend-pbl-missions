package starter;

import lombok.RequiredArgsConstructor;
import starter.dto.inventory.CreateOrderRequest;
import starter.service.InventoryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {
    private final InventoryService inventoryService;

    @PostMapping
    public ResponseEntity<?> createOrder(@RequestBody(required = false) CreateOrderRequest request) {
        return inventoryService.createOrder(request);
    }
}
