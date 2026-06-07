package com.ecommerce.payment;

public class StripeStrategy implements PaymentStrategy {
    
    @Override
    public void pay(double amount) {
        // In a real application, Stripe API integration logic would go here.
        System.out.println("💳 Paid $" + String.format("%.2f", amount) + " using Stripe.");
    }
}