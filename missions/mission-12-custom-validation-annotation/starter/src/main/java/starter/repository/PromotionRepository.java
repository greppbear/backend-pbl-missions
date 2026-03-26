package starter.repository;

import org.springframework.stereotype.Repository;
import starter.model.Promotion;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class PromotionRepository {
    private final AtomicLong sequence = new AtomicLong();
    private final Map<Long, Promotion> store = new LinkedHashMap<>();

    public Promotion save(Promotion promotion) {
        long id = sequence.incrementAndGet();
        Promotion saved = new Promotion(id, promotion.name(), promotion.discountPercent(), promotion.discountAmount(), promotion.startDate(), promotion.endDate());
        store.put(id, saved);
        return saved;
    }
}
