package starter.repository;

import starter.model.Order;
import org.springframework.stereotype.Repository;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class OrderRepository {
    private final AtomicLong sequence = new AtomicLong(0);
    private final Map<Long, Order> store = new ConcurrentHashMap<>();

    public Order save(String productName, int quantity) {
        long id = sequence.incrementAndGet();
        Order order = new Order(id, productName, quantity, "CREATED");
        store.put(id, order);
        return order;
    }

    public Order findById(Long id) {
        return store.get(id);
    }
}
