Airline- Ticket Booking System

**Project Information**
Project Title: Airline Ticket Booking System
Course: IT-OOPROG21
Section: 2E

**Group Members**
1. Jamaica O. Esgana
2. Cyril Je S. Baynosa

**Project Description**
The Airline Ticket Booking System is a Java-based console application that allows users to view available airplane seats, select seats, book tickets, and calculate the total payment. The system offers two types of seats: Regular and VIP. Each seat has its own ticket price, and additional charges apply to window seats. Once a seat is successfully booked, its status changes from Open to Booked, preventing another user from booking the same seat. This project demonstrates the use of Object-Oriented Programming (OOP) concepts in Java.
   
**Features**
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

**OOP Concepts Used**

1. Classes and Objects
The program uses different classes to represent airplane seats and booking operations.

Examples:
Seat
RegularSeat
VipSeat
BookingApp

3. Constructors
Constructors initialize the seat information when objects are created, including seat number, seat type, and window-seat status.
4. Encapsulation
Private fields are used to protect the data of each seat. Getter methods and controlled methods are used to access or update the information.
5. Inheritance
The RegularSeat and VipSeat classes inherit properties and methods from the abstract Seat class.
6. Abstraction
The Seat class is declared abstract and contains an abstract getPrice() method. Each subclass provides its own implementation of the method.
7. Polymorphism
A parent-type Seat array stores both Regular and VIP seat objects. The overridden getPrice() method provides different prices depending on the actual seat type.
8. Interface
The Bookable interface defines the book() and cancel() methods. These methods are implemented by the Seat class and can be accessed through an interface-type reference.
9. Arrays, Methods, Conditions, and Loops
The application uses arrays to store sample seat records, methods to organize operations, conditions to validate user choices, and loops to display seats and repeat the main menu.

**Class Descriptions: Class / Interface**

Bookable: Defines the booking and cancellation contract.
Seat: Abstract parent class containing common seat information and behavior.
RegularSeat: Represents Regular airplane seats and calculates Regular fares.
VipSeat: Represents VIP airplane seats and calculates VIP fares.
BookingApp: Main class that displays the menu and manages booking operations.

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
    
**Class Diagram**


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


**How to Compile and Run**
Requirements

1. Java Development Kit (JDK) 17 or later
2. Visual Studio Code or another Java IDE
3. Terminal or Command Prompt

Step 1: Open the Project : Open the Airline-Ticket-Booking-System folder in Visual Studio Code.
Step 2: Open the Terminal : In Visual Studio Code, select: Terminal → New Terminal
Step 3: Compile the Java Files : Run:javac src/*.java
If there are no compilation errors, the Java files have compiled successfully.

Step 4: Run the Application

Run: java -cp src BookingApp

Step 5: Use the Application

Follow the displayed menu:
[1] View Seats
[2] Book Seats
[3] Cancel a Booking
[0] Exit
Select an option and follow the instructions displayed in the console.

Sample Flight Information

Airline: Philippine Airlines
Flight Number: PA 204
Route: Cebu (CEB) to Manila (MNL)
Departure: December 17, 2026, 9:30 AM

Ticket Prices
Regular seat - PHP 3,500.00 (Window Add-on: PHP 250.00)
VIP seat - PHP 8,500.00 (Window Add-on: PHP 500.00)

**Group Contributions**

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
