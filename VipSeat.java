public class VipSeat extends Seat {
    private static final double FARE = 8500.00;
    private static final double WINDOW_ADD_ON = 500.00;

    public VipSeat(String seatNumber, boolean windowSeat) {
        super(seatNumber, "VIP", windowSeat);
    }

    @Override
    public double getPrice() {
        return FARE + (isWindowSeat() ? WINDOW_ADD_ON : 0.00);
    }
}
