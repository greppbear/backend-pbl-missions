import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import org.junit.jupiter.api.Test;

class AttendanceManagerPublicTest {
    @Test
    void nullInputShouldThrowIllegalArgumentException() {
        AttendanceManager m = new AttendanceManager();
        assertThrows(IllegalArgumentException.class, () -> m.markAttendance(null, "a@x.com", true));
        assertThrows(IllegalArgumentException.class, () -> m.markAttendance(LocalDate.now(), null, true));
    }
}
