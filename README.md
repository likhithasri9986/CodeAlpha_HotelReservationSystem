# 🏨 Hotel Reservation System

## Introduction

A professional console-based hotel reservation application. The system uses OOP design to support room search, bookings, cancellations, payment simulation, and CSV-based persistence.

## Status

![Java](https://img.shields.io/badge/Java-26.0.2-blue)
![Maven](https://img.shields.io/badge/Maven-3.9+-brightgreen)
![OOP](https://img.shields.io/badge/OOP-Yes-orange)
![Console](https://img.shields.io/badge/Console-App-lightgrey)
![File I/O](https://img.shields.io/badge/File%20I%2FO-CSV-yellow)

---

## 📌 About the Project

This project lets users view hotel rooms, search availability, create and cancel reservations, and view booking details. It stores room and reservation data in CSV files so application state persists between runs.

> Payment is simulated in the application and no real payment gateway is used.

---

## ✨ Features

- View all hotel rooms with category, price, and availability
- Search available rooms by date range and category
- Book rooms with guest name, phone, email, room number, and dates
- Calculate nights and total booking amount automatically
- Generate a unique reservation ID for each booking
- Simulate payment methods: UPI, Card, Cash
- View reservation details
- List all reservations
- Cancel reservations and restore room availability
- Persist rooms and reservations using CSV files

---

## 🔄 Reservation Workflow

1. Choose dates to search available rooms.
2. Select a room by room number.
3. Enter guest name, phone, and email.
4. Confirm check-in and check-out dates.
5. Review calculated nights and total cost.
6. Select a simulated payment method.
7. Save the reservation and view order details.

---

## 💳 Payment Simulation

- The payment flow is simulated in `PaymentService`.
- No real payment gateway or external network connection is used.
- Card payments include a simple simulated success/failure outcome.

---

## 💾 Data Persistence

The application uses CSV files under `data/`:

- `data/rooms.csv`
- `data/reservations.csv`

On startup, saved room and reservation data are loaded. If room data is missing, sample rooms are seeded automatically.

---

## 🧱 Technology & Architecture

The application is organized with clear responsibilities:

- `Main.java` — console menu and user interaction
- `HotelService.java` — booking, search, cancellation, and reservation logic
- `PaymentService.java` — payment simulation
- `FileManager.java` — CSV persistence
- `InputValidator.java` — input validation
- `Room.java`, `Guest.java`, `Reservation.java` — core data models
- `RoomCategory`, `ReservationStatus`, `PaymentMethod`, `PaymentStatus` — enums for structured values

---

## 📂 Project Structure

```text
HotelReservationSystem/
├── pom.xml
├── README.md
├── data/
│   ├── rooms.csv
│   └── reservations.csv
├── Screenshots
└── src/
    └── main/
        └── java/
            └── com/
                └── codealpha/
                    └── hotel/
                        ├── Main.java
                        ├── model/
                        │   ├── Guest.java
                        │   ├── Reservation.java
                        │   └── Room.java
                        ├── service/
                        │   ├── HotelService.java
                        │   └── PaymentService.java
                        └── util/
                            ├── FileManager.java
                            └── InputValidator.java
```

---

## 🛠️ Technologies Used

| Technology | Purpose |
| --- | --- |
| Java 26.0.2 | Application runtime and logic |
| Maven | Build and execution |
| Console | User interface |
| CSV / File I/O | Persistence storage |
| OOP | Structured, maintainable design |

---

## ▶️ How to Run

### 1. Clone the repository

git clone https://github.com/likhithasri9986/CodeAlpha_HotelReservationSystem.git

### 2. Navigate to the project

cd CodeAlpha_HotelReservationSystem

### 3. Check Java version

java -version

### 4. Compile the project

mvn clean compile

### 5. Run the application

mvn exec:java

---

## 🧪 Testing

Verified functionality present in the project:

- Room listing
- Available room search
- Booking with guest details and date validation
- Reservation details display
- Reservation cancellation
- Payment simulation

---

## 📸 Screenshots

| View | Screenshot |
| --- | --- |
| Main Menu | ![Main Menu](Screenshots/0-main-menu.png) |
| Room List | ![Room List](Screenshots/1-room-list.png) |
| Available Rooms | ![Available Rooms](Screenshots/2-available-rooms.png) |
| Room Search | ![Room Search](Screenshots/3-room-search.png) |
| All Reservations | ![All Reservations](Screenshots/4-all_reservations.png) |
| Reservation Details | ![Reservation Details](Screenshots/5-reservation-details.png) |
| Cancellation | ![Cancellation](Screenshots/6-cancellation.png) |

---

## 🚀 Future Enhancements

- Database integration for durable storage
- Real payment gateway integration
- GUI or web interface
- User authentication and booking accounts
- Email confirmation for reservations

---

## 👩‍💻 Author

B Likhitha Sri

Computer Science Student

Developed as a part of CodeAlpha Java Programming Internship

---

⭐ If you find this project useful, consider giving the repository a star!

