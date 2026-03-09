import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class MemberRegistryPublicTest {

    @Test
    void register_assignsIncrementalId() {
        MemberRegistry registry = new MemberRegistry();
        Member m1 = registry.register("kim", "kim@example.com");
        Member m2 = registry.register("lee", "lee@example.com");

        assertEquals(1L, m1.getId());
        assertEquals(2L, m2.getId());
    }

    @Test
    void register_duplicateEmail_throwsIllegalStateException() {
        MemberRegistry registry = new MemberRegistry();
        registry.register("kim", "kim@example.com");

        assertThrows(IllegalStateException.class, () -> registry.register("park", "kim@example.com"));
    }

    @Test
    void count_reflectsCurrentMembers() {
        MemberRegistry registry = new MemberRegistry();
        registry.register("kim", "kim@example.com");
        registry.register("lee", "lee@example.com");

        assertEquals(2, registry.count());
    }

    @Test
    void nullInput_throwsIllegalArgumentException() {
        MemberRegistry registry = new MemberRegistry();

        assertAll(
                () -> assertThrows(IllegalArgumentException.class, () -> registry.register(null, "a@x.com")),
                () -> assertThrows(IllegalArgumentException.class, () -> registry.register("kim", null)),
                () -> assertThrows(IllegalArgumentException.class, () -> registry.findById(null)),
                () -> assertThrows(IllegalArgumentException.class, () -> registry.deleteById(null))
        );
    }
}
