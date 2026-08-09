package com.codealpha.hotel.model;

public class Guest {
    private String name;
    private String phone;
    private String email;

    public Guest() {}

    public Guest(String name, String phone, String email) {
        this.name = name;
        this.phone = phone;
        this.email = email;
    }

    public String getName() { return name; }
    public String getPhone() { return phone; }
    public String getEmail() { return email; }

    @Override
    public String toString() {
        return String.format("%s (%s, %s)", name, phone, email);
    }
}
