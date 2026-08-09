package com.codealpha.hotel;

import com.codealpha.hotel.model.*;
import com.codealpha.hotel.service.HotelService;
import com.codealpha.hotel.service.PaymentService;
import com.codealpha.hotel.util.FileManager;
import com.codealpha.hotel.util.InputValidator;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class Main {
    private static final Scanner SCANNER = new Scanner(System.in);

    public static void main(String[] args) {
        FileManager fileManager = new FileManager("data");
        HotelService hotelService = new HotelService(fileManager);
        PaymentService paymentService = new PaymentService();

        while (true) {
            showMenu();
            System.out.print("Enter choice: ");
            String choice = SCANNER.nextLine().trim();
            try {
                switch (choice) {
                    case "1" -> viewAllRooms(hotelService);
                    case "2" -> searchAvailableRooms(hotelService);
                    case "3" -> bookRoom(hotelService, paymentService);
                    case "4" -> viewAllReservations(hotelService);
                    case "5" -> viewReservationDetails(hotelService);
                    case "6" -> cancelReservation(hotelService);
                    case "7" -> {
                        System.out.println("Exiting. Goodbye!");
                        System.exit(0);
                    }
                    default -> System.out.println("Invalid choice. Please try again.");
                }
            } catch (Exception e) {
                System.out.println("An error occurred: " + e.getMessage());
            }
            System.out.println();
        }
    }

    private static void showMenu() {
        System.out.println("========================================");
        System.out.println("       HOTEL RESERVATION SYSTEM");
        System.out.println("========================================");
        System.out.println("1. View All Rooms");
        System.out.println("2. Search Available Rooms");
        System.out.println("3. Book a Room");
        System.out.println("4. View All Reservations");
        System.out.println("5. View Reservation Details");
        System.out.println("6. Cancel Reservation");
        System.out.println("7. Exit");
        System.out.println("========================================");
    }

    private static void viewAllRooms(HotelService hotelService) {
        System.out.println("All Rooms:");
        hotelService.getAllRooms().forEach(System.out::println);
    }

    private static void searchAvailableRooms(HotelService hotelService) {
        try {
            System.out.print("Enter check-in date (YYYY-MM-DD): ");
            LocalDate checkIn = InputValidator.parseDate(SCANNER.nextLine().trim());
            System.out.print("Enter check-out date (YYYY-MM-DD): ");
            LocalDate checkOut = InputValidator.parseDate(SCANNER.nextLine().trim());
            System.out.println("Select category (STANDARD, DELUXE, SUITE) or press Enter for any:");
            String catInput = SCANNER.nextLine().trim();
            RoomCategory category = null;
            if (!catInput.isEmpty()) category = RoomCategory.valueOf(catInput.toUpperCase());
            List<com.codealpha.hotel.model.Room> results = hotelService.searchAvailableRooms(category, checkIn, checkOut);
            if (results.isEmpty()) System.out.println("No rooms available for the selected dates.");
            else results.forEach(System.out::println);
        } catch (Exception e) {
            System.out.println("Invalid input: " + e.getMessage());
        }
    }

    private static void bookRoom(HotelService hotelService, PaymentService paymentService) {
        try {
            System.out.print("Guest name: ");
            String name = SCANNER.nextLine().trim();
            if (!InputValidator.isValidName(name)) {
                System.out.println("Invalid name.");
                return;
            }
            System.out.print("Phone number: ");
            String phone = SCANNER.nextLine().trim();
            if (!InputValidator.isValidPhone(phone)) {
                System.out.println("Invalid phone.");
                return;
            }
            System.out.print("Email: ");
            String email = SCANNER.nextLine().trim();
            if (!InputValidator.isValidEmail(email)) {
                System.out.println("Invalid email.");
                return;
            }
            System.out.print("Room number: ");
            int roomNumber = Integer.parseInt(SCANNER.nextLine().trim());
            System.out.print("Check-in date (YYYY-MM-DD): ");
            LocalDate checkIn = InputValidator.parseDate(SCANNER.nextLine().trim());
            System.out.print("Check-out date (YYYY-MM-DD): ");
            LocalDate checkOut = InputValidator.parseDate(SCANNER.nextLine().trim());

            Optional<com.codealpha.hotel.model.Reservation> reservation = hotelService.createReservation(
                    name, phone, email, roomNumber, checkIn, checkOut);

            if (reservation.isEmpty()) {
                System.out.println("Booking failed.");
                return;
            }

            com.codealpha.hotel.model.Reservation r = reservation.get();
            System.out.println("Booking amount: " + r.getTotalAmount());
            System.out.println("Select payment method: 1. UPI  2. CARD  3. CASH");
            String pm = SCANNER.nextLine().trim();
            PaymentMethod method = switch (pm) {
                case "1" -> PaymentMethod.UPI;
                case "2" -> PaymentMethod.CARD;
                case "3" -> PaymentMethod.CASH;
                default -> PaymentMethod.CASH;
            };
            boolean paid = paymentService.processPayment(r.getTotalAmount(), method);
            r.setPaymentMethod(method);
            r.setPaymentStatus(paid ? PaymentStatus.SUCCESS : PaymentStatus.FAILED);
            r.setReservationStatus(paid ? ReservationStatus.CONFIRMED : ReservationStatus.PENDING);
            hotelService.saveReservations();
            hotelService.saveRooms();
            System.out.println(paid ? "Payment successful. Reservation confirmed." : "Payment failed. Reservation pending.");
            System.out.println("Reservation ID: " + r.getReservationId());
        } catch (Exception e) {
            System.out.println("Error during booking: " + e.getMessage());
        }
    }

    private static void viewAllReservations(HotelService hotelService) {
        System.out.println("All Reservations:");
        hotelService.getAllReservations().forEach(System.out::println);
    }

    private static void viewReservationDetails(HotelService hotelService) {
        System.out.print("Enter reservation ID: ");
        String id = SCANNER.nextLine().trim();
        hotelService.getReservationById(id).ifPresentOrElse(
                r -> System.out.println(r.detailedString()),
                () -> System.out.println("Reservation not found."));
    }

    private static void cancelReservation(HotelService hotelService) {
        System.out.print("Enter reservation ID to cancel: ");
        String id = SCANNER.nextLine().trim();
        boolean ok = hotelService.cancelReservation(id);
        System.out.println(ok ? "Reservation cancelled." : "Cancellation failed or not found.");
    }
}
