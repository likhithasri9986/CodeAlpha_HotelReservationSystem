package com.codealpha.hotel.util;

import com.codealpha.hotel.model.*;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class FileManager {
    private final Path dataDir;
    private final Path roomsFile;
    private final Path reservationsFile;

    public FileManager(String dataDirName) {
        dataDir = Path.of(dataDirName);
        roomsFile = dataDir.resolve("rooms.csv");
        reservationsFile = dataDir.resolve("reservations.csv");
        try {
            if (!Files.exists(dataDir)) Files.createDirectories(dataDir);
            if (!Files.exists(roomsFile)) {
                Files.createFile(roomsFile);
            }
            if (!Files.exists(reservationsFile)) Files.createFile(reservationsFile);
        } catch (IOException e) {
            throw new RuntimeException("Failed to initialize data directory: " + e.getMessage(), e);
        }
    }

    public List<Room> loadRooms() {
        List<Room> rooms = new ArrayList<>();
        try (BufferedReader r = Files.newBufferedReader(roomsFile)) {
            String line;
            boolean first = true;
            while ((line = r.readLine()) != null) {
                if (line.isBlank()) continue;
                if (first && line.startsWith("roomNumber")) { first = false; continue; }
                String[] parts = line.split(";");
                if (parts.length < 4) continue;
                int rn = Integer.parseInt(parts[0]);
                RoomCategory cat = RoomCategory.valueOf(parts[1].toUpperCase());
                double price = Double.parseDouble(parts[2]);
                boolean available = Boolean.parseBoolean(parts[3]);
                rooms.add(new Room(rn, cat, price, available));
            }
        } catch (IOException e) {
            throw new RuntimeException("Failed to load rooms: " + e.getMessage(), e);
        }
        return rooms;
    }

    public void saveRooms(List<Room> rooms) {
        try (BufferedWriter w = Files.newBufferedWriter(roomsFile)) {
            w.write("roomNumber;category;pricePerNight;available\n");
            for (Room room : rooms) {
                w.write(String.format("%d;%s;%.2f;%s\n",
                        room.getRoomNumber(), room.getCategory(), room.getPricePerNight(), room.isAvailable()));
            }
        } catch (IOException e) {
            throw new RuntimeException("Failed to save rooms: " + e.getMessage(), e);
        }
    }

    public List<Reservation> loadReservations() {
        List<Reservation> resList = new ArrayList<>();
        try (BufferedReader r = Files.newBufferedReader(reservationsFile)) {
            String line;
            boolean first = true;
            while ((line = r.readLine()) != null) {
                if (line.isBlank()) continue;
                if (first && line.startsWith("reservationId")) { first = false; continue; }
                String[] p = line.split(";");
                if (p.length < 14) continue;
                String id = p[0];
                String gName = p[1];
                String gPhone = p[2];
                String gEmail = p[3];
                int roomNumber = Integer.parseInt(p[4]);
                RoomCategory cat = RoomCategory.valueOf(p[5]);
                LocalDate checkIn = LocalDate.parse(p[6]);
                LocalDate checkOut = LocalDate.parse(p[7]);
                long nights = Long.parseLong(p[8]);
                double pricePerNight = Double.parseDouble(p[9]);
                double total = Double.parseDouble(p[10]);
                PaymentMethod pm = PaymentMethod.valueOf(p[11]);
                PaymentStatus ps = PaymentStatus.valueOf(p[12]);
                ReservationStatus rs = ReservationStatus.valueOf(p[13]);

                Guest g = new Guest(gName, gPhone, gEmail);
                Reservation resv = new Reservation(id, g, roomNumber, cat, checkIn, checkOut, nights, pricePerNight, total);
                resv.setPaymentMethod(pm);
                resv.setPaymentStatus(ps);
                resv.setReservationStatus(rs);
                resList.add(resv);
            }
        } catch (IOException e) {
            throw new RuntimeException("Failed to load reservations: " + e.getMessage(), e);
        }
        return resList;
    }

    public void saveReservations(List<Reservation> reservations) {
        try (BufferedWriter w = Files.newBufferedWriter(reservationsFile)) {
            w.write("reservationId;guestName;guestPhone;guestEmail;roomNumber;category;checkIn;checkOut;nights;pricePerNight;totalAmount;paymentMethod;paymentStatus;reservationStatus\n");
            for (Reservation r : reservations) {
                w.write(String.format("%s;%s;%s;%s;%d;%s;%s;%s;%d;%.2f;%.2f;%s;%s;%s\n",
                        r.getReservationId(), r.getGuest().getName(), r.getGuest().getPhone(), r.getGuest().getEmail(),
                        r.getRoomNumber(), r.getCategory(), r.getCheckIn(), r.getCheckOut(), r.getNights(),
                        r.getPricePerNight(), r.getTotalAmount(), r.getPaymentMethod(), r.getPaymentStatus(), r.getReservationStatus()));
            }
        } catch (IOException e) {
            throw new RuntimeException("Failed to save reservations: " + e.getMessage(), e);
        }
    }
}
