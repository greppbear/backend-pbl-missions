package starter.repository;

import starter.model.Product;
import org.springframework.stereotype.Repository;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class InventoryRepository {
    private final AtomicLong sequence = new AtomicLong(0);
    private final Map<Long, Product> store = new LinkedHashMap<>();

    public Product saveProduct(String name, int stock) {
        long id = sequence.incrementAndGet();
        Product product = new Product(id, name, stock);
        store.put(id, product);
        return product;
    }

    public Product findProduct(Long id) {
        return store.get(id);
    }

    public void updateProduct(Product updated) {
        store.put(updated.id(), updated);
    }
}
