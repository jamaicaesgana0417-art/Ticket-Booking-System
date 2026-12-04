public class RegularSeat extends Seat {
    private static final double FARE = 3500.00;
    private static final double WINDOW_ADD_ON = 250.00;

    public RegularSeat(String seatNumber, boolean windowSeat) {
        super(seatNumber, "Regular", windowSeat);
    }

    @Override
    public double getPrice() {
        return FARE + (isWindowSeat() ? WINDOW_ADD_ON : 0.00);
    }
}
