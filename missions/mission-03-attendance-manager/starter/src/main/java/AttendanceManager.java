import java.nio.file.Path;
import java.time.LocalDate;

public class AttendanceManager {

    public void markAttendance(LocalDate date, String memberEmail, boolean present) {
        throw new UnsupportedOperationException("TODO: implement markAttendance");
    }

    public boolean isPresent(LocalDate date, String memberEmail) {
        throw new UnsupportedOperationException("TODO: implement isPresent");
    }

    public void save(Path filePath) {
        throw new UnsupportedOperationException("TODO: implement save");
    }

    public void load(Path filePath) {
        throw new UnsupportedOperationException("TODO: implement load");
    }
}
