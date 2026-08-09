package com.codealpha.hotel.service;

import com.codealpha.hotel.model.PaymentMethod;

import java.util.Random;

public class PaymentService {
    private final Random random = new Random();

    public boolean processPayment(double amount, PaymentMethod method) {
        System.out.println("Processing payment of $" + String.format("%.2f", amount) + " via " + method);
        // Simulate simple success/failure
        try {
            Thread.sleep(300);
        } catch (InterruptedException ignored) {}
        return switch (method) {
            case CASH -> true;
            case UPI -> true;
            case CARD -> random.nextInt(10) != 0; // 10% chance card fails
        };
    }
}
