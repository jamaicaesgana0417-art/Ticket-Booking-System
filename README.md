Airline- Ticket Booking System

Project Information

Project Title: Airline Ticket Booking System
Course: IT-OOPROG21
Section: 2E

Group Members
1. Jamaica O. Esgana
2. Cyril Je S. Baynosa

Project Description

The Airline Ticket Booking System is a Java-based console application that allows users to view available airplane seats, select seats, book tickets, and calculate the total payment. The system offers two types of seats: Regular and VIP. Each seat has its own ticket price, and additional charges apply to window seats. Once a seat is successfully booked, its status changes from Open to Booked, preventing another user from booking the same seat. This project demonstrates the use of Object-Oriented Programming (OOP) concepts in Java.
   
Features

1. View Available Seats – Displays all airplane seats, their seat types, prices, and booking status.
2. Book Airplane Seats – Allows users to select one or more available seats.
3. Regular Seat Booking – Offers Regular seats with a base fare of ₱3,500.
4. VIP Seat Booking – Offers VIP seats with a base fare of ₱8,500.
5. Window Seat Additional Charge – Adds ₱250 for Regular window seats and ₱500 for VIP window seats.
6. Automatic Booking Status Update – Changes the selected seat status from Open to Booked.
7. Booking Validation – Prevents users from booking nonexistent or already-booked seats.
8. Automatic Price Calculation – Calculates the total price based on the selected seats.
9. Booking Summary – Displays the selected seat numbers, seat types, individual prices, and total amount.
10. Cancel Booking – Allows users to cancel an existing booking and make the seat available again.
11. Menu-Driven Interface – Provides an easy-to-use console menu for navigating the application.

OOP Concepts Used

1. Classes and Objects
The program uses different classes to represent airplane seats and booking operations.
Examples:
Seat
RegularSeat
VipSeat
BookingApp
2. Constructors
Constructors initialize the seat information when objects are created, including seat number, seat type, and window-seat status.
3. Encapsulation
Private fields are used to protect the data of each seat. Getter methods and controlled methods are used to access or update the information.
4. Inheritance
The RegularSeat and VipSeat classes inherit properties and methods from the abstract Seat class.
5. Abstraction
The Seat class is declared abstract and contains an abstract getPrice() method. Each subclass provides its own implementation of the method.
6. Polymorphism
A parent-type Seat array stores both Regular and VIP seat objects. The overridden getPrice() method provides different prices depending on the actual seat type.
7. Interface
The Bookable interface defines the book() and cancel() methods. These methods are implemented by the Seat class and can be accessed through an interface-type reference.
8. Arrays, Methods, Conditions, and Loops
The application uses arrays to store sample seat records, methods to organize operations, conditions to validate user choices, and loops to display seats and repeat the main menu.

Project Structure

Ticket-Booking-System/
│
├── README.md
│
└── src/
    ├── Bookable.java
    ├── Seat.java
    ├── RegularSeat.java
    ├── VipSeat.java
    └── BookingApp.java
    
Class Diagram


classDiagram
    class Bookable {
        <<interface>>
        +book() boolean
        +cancel() boolean
    }

    class Seat {
        <<abstract>>
        -String seatNumber
        -String seatType
        -boolean windowSeat
        -boolean booked
        +Seat(String, String, boolean)
        +getSeatNumber() String
        +getSeatType() String
        +isBooked() boolean
        +getStatus() String
        +getPrice()* double
        +book() boolean
        +cancel() boolean
        +displayInfo() void
    }

    class RegularSeat {
        -double FARE
        -double WINDOW_ADD_ON
        +RegularSeat(String, boolean)
        +getPrice() double
    }

    class VipSeat {
        -double FARE
        -double WINDOW_ADD_ON
        +VipSeat(String, boolean)
        +getPrice() double
    }

    class BookingApp {
        +main(String[]) void
        -displaySeats() void
        -bookSeats() void
        -cancelBooking() void
        -findSeat(String) Seat
    }

    Bookable <|.. Seat
    Seat <|-- RegularSeat
    Seat <|-- VipSeat
    BookingApp --> Seat


How to Compile and Run the Program
To run the Application

After successful compilation, enter:
java -cp src BookingApp

Use the Application
Follow the menu displayed in the console to view available seats, book seats, cancel bookings, and view the booking summary.


Group Contributions

Jamaica O. Esgana
- Developed the abstract Seat class.
- Implemented the RegularSeat subclass.
- Developed the main BookingApp class.
- Developed the Bookable interface.
- Contributed to testing and documentation.


Cyril Je S. Baynosa
- Make the README.md
- Implemented the VipSeat subclass.
- Worked on seat information, constructors, and booking status.
- Worked on the booking menu, seat selection, validation, and booking summary.
  
Both members: Collaborated in testing, debugging, reviewing the complete application, and preparing for the project defense.

Worked on the booking menu, seat selection, validation, and booking summary.
Both members: Collaborated in testing, debugging, reviewing the complete application, and preparing for the project defense.
