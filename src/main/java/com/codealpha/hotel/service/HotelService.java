package com.codealpha.hotel.service;

import com.codealpha.hotel.model.*;
import com.codealpha.hotel.util.FileManager;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.stream.Collectors;

public class HotelService {
    private final FileManager fileManager;
    private final List<Room> rooms = new ArrayList<>();
    private final List<Reservation> reservations = new ArrayList<>();

    public HotelService(FileManager fileManager) {
        this.fileManager = fileManager;
        loadData();
    }

    private void loadData() {
        try {
            rooms.clear();
            reservations.clear();
            rooms.addAll(fileManager.loadRooms());
            reservations.addAll(fileManager.loadReservations());
            if (rooms.isEmpty()) {
                seedRooms();
                saveRooms();
            }
            // update room availability based on current reservations
            updateRoomAvailability();
        } catch (Exception e) {
            seedRooms();
            saveRooms();
        }
    }

    private void seedRooms() {
        rooms.add(new Room(101, RoomCategory.STANDARD, 80.0, true));
        rooms.add(new Room(102, RoomCategory.STANDARD, 85.0, true));
        rooms.add(new Room(103, RoomCategory.STANDARD, 82.0, true));
        rooms.add(new Room(201, RoomCategory.DELUXE, 120.0, true));
        rooms.add(new Room(202, RoomCategory.DELUXE, 125.0, true));
        rooms.add(new Room(301, RoomCategory.SUITE, 200.0, true));
        rooms.add(new Room(302, RoomCategory.SUITE, 220.0, true));
    }

    public List<Room> getAllRooms() { return Collections.unmodifiableList(rooms); }

    public List<Reservation> getAllReservations() { return Collections.unmodifiableList(reservations); }

    public Optional<Reservation> getReservationById(String id) {
        return reservations.stream().filter(r -> r.getReservationId().equals(id)).findFirst();
    }

    public List<Room> searchAvailableRooms(RoomCategory category, LocalDate checkIn, LocalDate checkOut) {
        if (checkOut.isBefore(checkIn) || checkOut.equals(checkIn)) throw new IllegalArgumentException("Check-out must be after check-in");
        return rooms.stream()
                .filter(r -> (category == null || r.getCategory() == category))
                .filter(r -> isRoomAvailableForDates(r.getRoomNumber(), checkIn, checkOut))
                .collect(Collectors.toList());
    }

    private boolean isRoomAvailableForDates(int roomNumber, LocalDate checkIn, LocalDate checkOut) {
        for (Reservation res : reservations) {
            if (res.getRoomNumber() != roomNumber) continue;
            if (res.getReservationStatus() == ReservationStatus.CANCELLED) continue;
            // overlap check: not (res.checkOut <= checkIn || res.checkIn >= checkOut)
            if (!(res.getCheckOut().isBefore(checkIn) || res.getCheckOut().equals(checkIn) || res.getCheckIn().isAfter(checkOut) || res.getCheckIn().equals(checkOut))) {
                return false;
            }
        }
        return true;
    }

    public Optional<Reservation> createReservation(String guestName, String phone, String email,
                                                   int roomNumber, LocalDate checkIn, LocalDate checkOut) {
        Room room = rooms.stream().filter(r -> r.getRoomNumber() == roomNumber).findFirst().orElse(null);
        if (room == null) {
            System.out.println("Room does not exist.");
            return Optional.empty();
        }
        if (checkOut.isBefore(checkIn) || checkOut.equals(checkIn)) {
            System.out.println("Invalid dates.");
            return Optional.empty();
        }
        if (!isRoomAvailableForDates(roomNumber, checkIn, checkOut)) {
            System.out.println("Room is not available for selected dates.");
            return Optional.empty();
        }
        long nights = ChronoUnit.DAYS.between(checkIn, checkOut);
        double total = nights * room.getPricePerNight();
        String id = UUID.randomUUID().toString();
        Guest guest = new Guest(guestName, phone, email);
        Reservation reservation = new Reservation(id, guest, roomNumber, room.getCategory(), checkIn, checkOut, nights, room.getPricePerNight(), total);
        reservation.setReservationStatus(ReservationStatus.PENDING);
        reservation.setPaymentStatus(PaymentStatus.PENDING);
        reservations.add(reservation);
        saveReservations();
        // update availability flags and persist
        updateRoomAvailability();
        saveRooms();
        return Optional.of(reservation);
    }

    public boolean cancelReservation(String reservationId) {
        Optional<Reservation> opt = getReservationById(reservationId);
        if (opt.isEmpty()) return false;
        Reservation r = opt.get();
        if (r.getReservationStatus() == ReservationStatus.CANCELLED) return false;
        r.setReservationStatus(ReservationStatus.CANCELLED);
        saveReservations();
        // update availability flags and persist
        updateRoomAvailability();
        saveRooms();
        return true;
    }

    private void updateRoomAvailability() {
        LocalDate today = LocalDate.now();
        for (Room room : rooms) {
            boolean avail = isRoomAvailableForDates(room.getRoomNumber(), today, today.plusDays(1));
            room.setAvailable(avail);
        }
    }

    public void saveRooms() { fileManager.saveRooms(rooms); }
    public void saveReservations() { fileManager.saveReservations(reservations); }
}
