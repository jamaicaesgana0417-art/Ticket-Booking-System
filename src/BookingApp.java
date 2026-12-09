import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class BookingApp {
    private static final String AIRLINE = "Philippine Airlines";
    private static final String FLIGHT_NO = "PA 204";
    private static final String ROUTE = "Cebu (CEB) -> Manila (MNL)";
    private static final String FLIGHT_DATE = "December 14, 2026";
    private static final String DEPARTURE = "7:30 AM";

    private static final Seat[] seats = {
        new RegularSeat("A1", true),
        new RegularSeat("A2", false),
        new RegularSeat("A3", false),
        new RegularSeat("A4", true),
        new RegularSeat("B1", true),
        new RegularSeat("B2", false),
        new VipSeat("C1", true),
        new VipSeat("C2", false),
        new VipSeat("C3", false),
        new VipSeat("C4", true)
    };

    private static final Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        do {
            printHeader();
            System.out.println("\n[1] View seats");
            System.out.println("[2] Book seats");
            System.out.println("[3] Cancel a booking");
            System.out.println("[0] Exit");
            choice = readInt("Choose: ");

            switch (choice) {
                case 1:
                    displaySeats();
                    break;
                case 2:
                    bookSeats();
                    break;
                case 3:
                    cancelBooking();
                    break;
                case 0:
                    System.out.println("Thank you for choosing " + AIRLINE + ".");
                    break;
                default:
                    System.out.println("Invalid menu choice. Please choose 0 to 3.");
            }
            if (choice != 0) {
                System.out.println("\nPress Enter to return to the menu...");
                input.nextLine();
            }
        } while (choice != 0);
    }

    private static void printHeader() {
        System.out.println("\n==============================================");
        System.out.println("          " + AIRLINE + " - TICKET BOOKING");
        System.out.println("==============================================");
        System.out.println("Flight: " + FLIGHT_NO + " | " + ROUTE);
        System.out.println("Date: " + FLIGHT_DATE + " | Departure: " + DEPARTURE);
        System.out.println("----------------------------------------------");
    }

    private static void displaySeats() {
        System.out.println("\nSEAT LIST");
        System.out.printf("%-5s %-9s %-9s %s%n", "Seat", "Type", "Status", "Fare");
        for (Seat seat : seats) {
            seat.displayInfo();
        }
    }

    private static void bookSeats() {
    List<Seat> selectedSeats = new ArrayList<>();
    System.out.println("\nBOOK SEATS (type DONE when finished)");
    displaySeats();

    while (true) {
        System.out.print("\nEnter seat number ([X]Return menu): ");
        String seatNumber = input.nextLine().trim().toUpperCase();
        if (seatNumber.equals("X")) {
            break;     
        }

        Seat selected = findSeat(seatNumber);
        if (selected == null) {
            System.out.println("Seat does not exist. Check the seat list and try again.");
        } else if (selected.isBooked()) {
            System.out.println(seatNumber + " is already booked.");
        } else if (selectedSeats.contains(selected)) {
            System.out.println(seatNumber + " is already in your current selection.");
        } else {
            selectedSeats.add(selected);
            System.out.println(seatNumber + " added to your selection. (Selected so far: "
                    + selectedSeats.size() + ")");

            String action;
            while (true) {
                System.out.print("\n[Y] Add seat, [F] Finish, [X] Cancel: ");
                action = input.nextLine().trim().toUpperCase();
                if (action.equals("Y") || action.equals("F") || action.equals("X")) {
                    break;
                }
                System.out.println("Invalid input. Please enter Y, F, or X.");
            }

            if (action.equals("Y")) {
                continue;
            }
            if (action.equals("X")) {
                selectedSeats.clear();
                System.out.println("Selection cancelled and reset. No seats were booked.");
                return;
            }
            break;
        }
    }

    if (selectedSeats.isEmpty()) {
        System.out.println("No seats selected. No booking was made.");
        return;
    }

    // Commit the selected seats only after the user finishes selecting.
    double total = 0.0;
    System.out.println("\n============== BOOKING SUMMARY ==============");
    System.out.println("Passenger: Group / Walk-in Passenger");
    System.out.println("Flight: " + FLIGHT_NO + " | " + ROUTE);
    System.out.println("Travel date: " + FLIGHT_DATE);
    System.out.println("----------------------------------------------");
    for (Seat seat : selectedSeats) {
        Bookable bookingAction = seat;
        if (bookingAction.book()) {
            System.out.printf("%-8s %-9s PHP %,10.2f%n",
                    seat.getSeatNumber(), seat.getSeatType(), seat.getPrice());
            total += seat.getPrice();
        }
    }
    
    System.out.println("----------------------------------------------");
    System.out.printf("TOTAL: PHP %,10.2f%n", total);
    System.out.println("Booking completed. Selected seats are now Booked.");
    System.out.println("==============================================");   
    }
    
    private static void cancelBooking() {
    while (true) {
        List<Seat> bookedSeats = new ArrayList<>();
        for (Seat seat : seats) {
            if (seat.isBooked()) {
                bookedSeats.add(seat);
            }
        }

        System.out.println("\nCURRENTLY BOOKED SEATS");
        if (bookedSeats.isEmpty()) {
            System.out.println("There are currently no booked seats to cancel.");
            return;
        }

        System.out.printf("%-5s %-9s %s%n", "Seat", "Type", "Fare");
        for (Seat seat : bookedSeats) {
            System.out.printf("%-5s %-9s PHP %,10.2f%n",
                    seat.getSeatNumber(), seat.getSeatType(), seat.getPrice());
        }

        System.out.print("\nEnter booked seat number to cancel (or DONE): ");
        String seatNumber = input.nextLine().trim().toUpperCase();

        if (seatNumber.equals("DONE")) {
            System.out.println("Finished cancelling bookings.");
            break;
        }

        Seat seat = findSeat(seatNumber);
        if (seat == null) {
            System.out.println("Seat does not exist.");
        } else if (!seat.isBooked()) {
            System.out.println(seatNumber + " is not currently booked.");
        } else {
            Bookable bookingAction = seat;
            if (bookingAction.cancel()) {
                System.out.println("Booking for " + seatNumber + " has been cancelled. Seat is Open again.");
                }
            }
        }
    }

    private static Seat findSeat(String seatNumber) {
        for (Seat seat : seats) {
            if (seat.getSeatNumber().equalsIgnoreCase(seatNumber)) {
                return seat;
            }
        }
        return null;
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = input.nextLine().trim();
            try {
                return Integer.parseInt(value);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }
}
