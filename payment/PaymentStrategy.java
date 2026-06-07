package com.ecommerce.payment;

public interface PaymentStrategy {
    /**
     * Executes the payment for the given amount.
     * @param amount The total cost to be charged.
     */
    void pay(double amount);
}