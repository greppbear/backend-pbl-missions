package starter.repository;

import starter.model.User;
import org.springframework.stereotype.Repository;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class UserRepository {
    private final AtomicLong sequence = new AtomicLong(0);
    private final Map<String, User> usersByEmail = new LinkedHashMap<>();

    public boolean existsByEmail(String email) {
        return usersByEmail.containsKey(email);
    }

    public User save(String email, String passwordHash) {
        long id = sequence.incrementAndGet();
        User user = new User(id, email, passwordHash);
        usersByEmail.put(email, user);
        return user;
    }

    public User findByEmail(String email) {
        return usersByEmail.get(email);
    }
}
