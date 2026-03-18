package starter.repository;

import starter.model.AuditLog;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class AuditLogRepository {
    private final AtomicLong sequence = new AtomicLong(0);
    private final List<AuditLog> store = new CopyOnWriteArrayList<>();

    public AuditLog save(String action, Long orderId, String detail) {
        long id = sequence.incrementAndGet();
        AuditLog log = new AuditLog(id, action, orderId, detail, Instant.now().toString());
        store.add(log);
        return log;
    }

    public List<AuditLog> findAll() {
        return List.copyOf(store);
    }
}
