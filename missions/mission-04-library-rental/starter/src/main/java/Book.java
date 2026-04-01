import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class Book {
    private final Long id;
    private final String title;
    private final boolean rented;
    private final String renter;
}
