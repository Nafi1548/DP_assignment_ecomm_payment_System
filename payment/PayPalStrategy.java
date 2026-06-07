package com.ecommerce.payment;

public class PayPalStrategy implements PaymentStrategy {
    
    @Override
    public void pay(double amount) {
        // In a real application, PayPal API integration logic would go here.
        System.out.println("💸 Paid $" + String.format("%.2f", amount) + " using PayPal.");
    }
}