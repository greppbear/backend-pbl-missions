package starter.repository;

import starter.dto.order.OrderLineResponse;
import starter.model.Order;
import org.springframework.stereotype.Repository;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class OrderRepository {
    private final AtomicLong sequence = new AtomicLong(0);
    private final Map<Long, Order> store = new LinkedHashMap<>();

    public Order save(int totalPrice, List<OrderLineResponse> lines) {
        long id = sequence.incrementAndGet();
        Order order = new Order(id, totalPrice, lines);
        store.put(id, order);
        return order;
    }

    public Order findById(Long id) {
        return store.get(id);
    }
}
