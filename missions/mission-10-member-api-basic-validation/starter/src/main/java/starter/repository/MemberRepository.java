package starter.repository;

import org.springframework.stereotype.Repository;
import starter.model.Member;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class MemberRepository {
    private final AtomicLong sequence = new AtomicLong();
    private final Map<Long, Member> store = new LinkedHashMap<>();

    public boolean existsByEmail(String email) {
        return store.values().stream().anyMatch(member -> member.email().equalsIgnoreCase(email));
    }

    public Member save(String name, String email, int age) {
        long id = sequence.incrementAndGet();
        Member saved = new Member(id, name, email, age);
        store.put(id, saved);
        return saved;
    }
}
