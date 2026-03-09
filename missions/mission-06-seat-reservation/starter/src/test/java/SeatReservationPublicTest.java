import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class SeatReservationPublicTest {
    @Test
    void addSeatShouldValidateInput() {
        SeatReservationService s = new SeatReservationService();
        assertThrows(IllegalArgumentException.class, () -> s.addSeat(null));
    }
}
