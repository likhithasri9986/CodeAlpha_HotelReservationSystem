package com.codealpha.hotel.model;

public class Room {
    private int roomNumber;
    private RoomCategory category;
    private double pricePerNight;
    private boolean available;

    public Room() {}

    public Room(int roomNumber, RoomCategory category, double pricePerNight, boolean available) {
        this.roomNumber = roomNumber;
        this.category = category;
        this.pricePerNight = pricePerNight;
        this.available = available;
    }

    public int getRoomNumber() { return roomNumber; }
    public RoomCategory getCategory() { return category; }
    public double getPricePerNight() { return pricePerNight; }
    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }

    @Override
    public String toString() {
        return String.format("Room %d | %s | $%.2f/night | Available: %s",
                roomNumber, category, pricePerNight, available);
    }
}
