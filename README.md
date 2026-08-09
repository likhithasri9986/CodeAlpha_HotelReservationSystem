
# HotelReservationSystem

## Project Overview

HotelReservationSystem is a simple, console-based sample application implemented for the CodeAlpha Internship — Java Programming (Task 4: Hotel Reservation System). The application demonstrates an object-oriented Java program that handles room listing, searching, booking, payment simulation, reservation management and file-based persistence.

This project is an educational sample and is NOT a production or real-world hotel booking system. Payment is simulated and no real payment networks are used.

## Key Features

- View all hotel rooms with category, price and availability
- Search available rooms for a given date range and optional category
- Book a room with guest name, phone and email, and check-in/check-out dates
- Calculate number of nights and total booking amount (price-per-night × nights)
- Generate a unique reservation ID for each booking
- Simulate payment (UPI, Card, Cash) — clearly simulated, not real
- View reservation details and list all reservations
- Cancel reservations (reservation status set to CANCELLED and room availability updated)
- Persistent storage using simple CSV files under `data/`

## Room Categories

- STANDARD
- DELUXE
- SUITE

## Booking Process (console)

1. Choose `Book a Room` from the main menu.
2. Enter guest details (name, phone, email).
3. Provide room number and check-in/check-out dates (YYYY-MM-DD).
4. The system validates input, checks availability, computes nights and total.
5. Select a payment method (UPI / Card / Cash). Payment is simulated.
6. On simulated success the reservation is confirmed and saved to disk; on failure, the reservation remains pending.

## Cancellation

- Select `Cancel Reservation` from the menu and provide the reservation ID.
- The reservation status will be changed to `CANCELLED`, and the room availability will be updated and saved.

## Payment Simulation

- Payment is simulated inside the app (`PaymentService`).
- No external payment gateways or networks are contacted. Card payments include a small simulated chance of failure to demonstrate handling of failed payments.

## Persistence (File I/O)

- Rooms and reservations are stored as semicolon-separated CSV files in the `data/` directory:
  - `data/rooms.csv`
  - `data/reservations.csv`
- On startup the app loads these files. If room data is missing, a set of sample rooms is seeded automatically and saved.

## OOP Concepts Used

- Encapsulation: private fields with getters/setters in model classes (`Room`, `Guest`, `Reservation`).
- Abstraction & Separation of concerns: `HotelService` (business logic), `PaymentService` (payment simulation), `FileManager` (persistence), `InputValidator` (validation), `Main` (UI). 
- Use of `enum` types: `RoomCategory`, `ReservationStatus`, `PaymentMethod`, `PaymentStatus`.

## Technologies

- Java (configured for Java 26 in the project build)
- Apache Maven (build tool)

> Note: The project is configured and compiled with Java 26. The README reflects the actual project configuration.

## Project Structure

HotelReservationSystem/
├── pom.xml
├── README.md
├── data/
│   ├── rooms.csv
│   └── reservations.csv
└── src/
    └── main/
        └── java/
            └── com/
                └── codealpha/
                    └── hotel/
                        ├── Main.java
                        ├── model/
                        │   ├── Room.java
                        │   ├── Guest.java
                        │   └── Reservation.java
                        ├── service/
                        │   ├── HotelService.java
                        │   └── PaymentService.java
                        └── util/
                            ├── FileManager.java
                            └── InputValidator.java

## How to Build and Run

Prerequisites:
- Java 26 JDK installed
- Apache Maven 3.9+

Build and run from project root:

```bash
mvn clean compile
mvn exec:java
```

The application runs in the console and displays a numbered menu.

## Example Console Output

An example snippet of the main menu and a booking flow:

```
========================================
       HOTEL RESERVATION SYSTEM
========================================
1. View All Rooms
2. Search Available Rooms
3. Book a Room
4. View All Reservations
5. View Reservation Details
6. Cancel Reservation
7. Exit
========================================
Enter choice: 3
Guest name: Alice Example
Phone number: +1234567890
Email: alice@example.com
Room number: 101
Check-in date (YYYY-MM-DD): 2026-09-01
Check-out date (YYYY-MM-DD): 2026-09-03
Booking amount: 160.0
Select payment method: 1. UPI  2. CARD  3. CASH
1
Processing payment of $160.00 via UPI
Payment successful. Reservation confirmed.
Reservation ID: 7f9b2b5a-...-e3a2
```

## Testing Performed

- `mvn clean compile` — project compiles successfully.
- Manual console tests executed: viewing rooms, searching availability, creating reservations, viewing reservation details, cancelling reservations, and verifying CSV persistence under `data/`.
- Basic input validation checkpoints for name, phone, email, and date parsing.

## Future Enhancements (non-required)

- More robust CSV handling / escaping for user input containing separators.
- Per-date availability calendar rather than a single `available` flag.
- Unit tests and integration tests.
- Better console UI/formatting and confirmation prompts.

## Author

- Prepared for CodeAlpha Internship — Java Programming (Task 4: Hotel Reservation System)
- Author: (Your Name Here)

---

If you want, I can add a small example test script or package the project into a ZIP for submission.

