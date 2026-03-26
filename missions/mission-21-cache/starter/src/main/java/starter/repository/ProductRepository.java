package starter.repository;

import starter.model.Product;
import org.springframework.stereotype.Repository;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class ProductRepository {
    private final AtomicLong sequence = new AtomicLong(0);
    private final Map<Long, Product> store = new ConcurrentHashMap<>();

    public Product save(String name, int price) {
        long id = sequence.incrementAndGet();
        Product product = new Product(id, name, price);
        store.put(id, product);
        return product;
    }

    // TODO: 캐시를 적용하세요. 동일 상품 반복 조회 시 저장소에 접근하지 않아야 합니다.
    public Product findById(Long id) {
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        return store.get(id);
    }

    // TODO: 수정 시 해당 상품의 캐시를 무효화하세요.
    public Product update(Product product) {
        store.put(product.id(), product);
        return product;
    }

    // TODO: 삭제 시 해당 상품의 캐시를 무효화하세요.
    public void deleteById(Long id) {
        store.remove(id);
    }
}
