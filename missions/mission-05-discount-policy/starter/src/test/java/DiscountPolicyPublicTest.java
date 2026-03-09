import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class DiscountPolicyPublicTest {
    @Test
    void nullPolicyShouldThrowIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> new OrderCalculator(null));
    }
}
