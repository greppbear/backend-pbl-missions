public class Seat {
    private final String seatNumber;
    private final boolean reserved;
    private final String reserver;

    public Seat(String seatNumber, boolean reserved, String reserver) {
        this.seatNumber = seatNumber;
        this.reserved = reserved;
        this.reserver = reserver;
    }

    public String getSeatNumber() { return seatNumber; }
    public boolean isReserved() { return reserved; }
    public String getReserver() { return reserver; }
}
