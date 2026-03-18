package starter.repository;

import starter.model.Notification;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class NotificationRepository {
    private final AtomicLong sequence = new AtomicLong(0);
    private final List<Notification> store = new CopyOnWriteArrayList<>();

    public Notification save(Long orderId, String message) {
        long id = sequence.incrementAndGet();
        Notification notification = new Notification(id, orderId, message, Instant.now().toString());
        store.add(notification);
        return notification;
    }

    public List<Notification> findAll() {
        return List.copyOf(store);
    }
}
