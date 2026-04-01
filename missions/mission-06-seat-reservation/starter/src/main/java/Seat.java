import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class Seat {
    private final String seatNumber;
    private final boolean reserved;
    private final String reserver;
}
