package starter.repository;

import starter.model.Product;
import org.springframework.stereotype.Repository;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class ProductRepository {
    private final AtomicLong sequence = new AtomicLong(0);
    private final Map<Long, Product> store = new LinkedHashMap<>();

    public Product save(String name, int price) {
        long id = sequence.incrementAndGet();
        Product product = new Product(id, name, price);
        store.put(id, product);
        return product;
    }

    public Product findById(Long id) {
        return store.get(id);
    }
}
