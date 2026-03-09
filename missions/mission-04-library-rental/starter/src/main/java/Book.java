public class Book {
    private final Long id;
    private final String title;
    private final boolean rented;
    private final String renter;

    public Book(Long id, String title, boolean rented, String renter) {
        this.id = id;
        this.title = title;
        this.rented = rented;
        this.renter = renter;
    }

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public boolean isRented() { return rented; }
    public String getRenter() { return renter; }
}
