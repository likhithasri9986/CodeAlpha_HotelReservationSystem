package com.codealpha.hotel.model;

import java.time.LocalDate;

public class Reservation {
    private String reservationId;
    private Guest guest;
    private int roomNumber;
    private RoomCategory category;
    private LocalDate checkIn;
    private LocalDate checkOut;
    private long nights;
    private double pricePerNight;
    private double totalAmount;
    private PaymentMethod paymentMethod = PaymentMethod.CASH;
    private PaymentStatus paymentStatus = PaymentStatus.PENDING;
    private ReservationStatus reservationStatus = ReservationStatus.PENDING;

    public Reservation() {}

    public Reservation(String reservationId, Guest guest, int roomNumber, RoomCategory category,
                       LocalDate checkIn, LocalDate checkOut, long nights,
                       double pricePerNight, double totalAmount) {
        this.reservationId = reservationId;
        this.guest = guest;
        this.roomNumber = roomNumber;
        this.category = category;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
        this.nights = nights;
        this.pricePerNight = pricePerNight;
        this.totalAmount = totalAmount;
    }

    public String getReservationId() { return reservationId; }
    public Guest getGuest() { return guest; }
    public int getRoomNumber() { return roomNumber; }
    public RoomCategory getCategory() { return category; }
    public LocalDate getCheckIn() { return checkIn; }
    public LocalDate getCheckOut() { return checkOut; }
    public long getNights() { return nights; }
    public double getPricePerNight() { return pricePerNight; }
    public double getTotalAmount() { return totalAmount; }
    public PaymentMethod getPaymentMethod() { return paymentMethod; }
    public PaymentStatus getPaymentStatus() { return paymentStatus; }
    public ReservationStatus getReservationStatus() { return reservationStatus; }

    public void setPaymentMethod(PaymentMethod paymentMethod) { this.paymentMethod = paymentMethod; }
    public void setPaymentStatus(PaymentStatus paymentStatus) { this.paymentStatus = paymentStatus; }
    public void setReservationStatus(ReservationStatus reservationStatus) { this.reservationStatus = reservationStatus; }

    @Override
    public String toString() {
        return String.format("Reservation %s | %s | Room %d | %s to %s | Status: %s",
                reservationId, guest.getName(), roomNumber, checkIn, checkOut, reservationStatus);
    }

    public String detailedString() {
        return "Reservation Details:\n" +
                "Reservation ID: " + reservationId + "\n" +
                "Guest: " + guest + "\n" +
                "Room: " + roomNumber + " (" + category + ")\n" +
                "Check-in: " + checkIn + "\n" +
                "Check-out: " + checkOut + "\n" +
                "Nights: " + nights + "\n" +
                "Price/night: $" + pricePerNight + "\n" +
                "Total: $" + totalAmount + "\n" +
                "Payment method: " + paymentMethod + "\n" +
                "Payment status: " + paymentStatus + "\n" +
                "Reservation status: " + reservationStatus;
    }
}
