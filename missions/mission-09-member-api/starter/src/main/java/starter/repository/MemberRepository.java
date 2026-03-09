package starter.repository;

import starter.model.Member;
import org.springframework.stereotype.Repository;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class MemberRepository {
    private final AtomicLong sequence = new AtomicLong(0);
    private final Map<Long, Member> store = new LinkedHashMap<>();

    public Member save(String name, String email, int age) {
        long id = sequence.incrementAndGet();
        Member member = new Member(id, name, email, age);
        store.put(id, member);
        return member;
    }

    public boolean existsByEmail(String email) {
        return store.values().stream().anyMatch(x -> x.email().equalsIgnoreCase(email));
    }

    public Member findById(Long id) {
        return store.get(id);
    }
}
