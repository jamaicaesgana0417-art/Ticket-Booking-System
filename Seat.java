public abstract class Seat implements Bookable {
    private final String seatNumber;
    private final String seatType;
    private final boolean windowSeat;
    private boolean booked;

    public Seat(String seatNumber, String seatType, boolean windowSeat) {
        this.seatNumber = seatNumber;
        this.seatType = seatType;
        this.windowSeat = windowSeat;
        this.booked = false;
    }

    public String getSeatNumber() {
        return seatNumber;
    }

    public String getSeatType() {
        return seatType;
    }

    public boolean isBooked() {
        return booked;
    }

    public String getStatus() {
        return booked ? "Booked" : "Open";
    }

    protected boolean isWindowSeat() {
        return windowSeat;
    }

    // Each child class supplies its own fare.
    public abstract double getPrice();

    public void displayInfo() {
        System.out.printf("%-5s %-9s %-9s PHP %,10.2f%n",
                seatNumber, seatType, getStatus(), getPrice());
    }

    @Override
    public boolean book() {
        if (booked) {
            return false;
        }
        booked = true;
        return true;
    }

    @Override
    public boolean cancel() {
        if (!booked) {
            return false;
        }
        booked = false;
        return true;
    }
}
