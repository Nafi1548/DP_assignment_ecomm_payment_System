package com.ecommerce.fulfillment;

import com.ecommerce.notification.Notifier;
import com.ecommerce.payment.PaymentStrategy;

public abstract class OrderFulfillment {
    protected PaymentStrategy paymentStrategy;
    protected Notifier notifier;
    protected double cartTotal;

    public OrderFulfillment(PaymentStrategy paymentStrategy, Notifier notifier, double cartTotal) {
        this.paymentStrategy = paymentStrategy;
        this.notifier = notifier;
        this.cartTotal = cartTotal;
    }

    // The Template Method: This is marked 'final' so the sequence cannot be altered
    public final void processOrder() {
        checkInventory();
        double finalTotal = calculateTaxes();
        processPayment(finalTotal);
        deliverProduct();
        sendNotifications();
    }

    // Abstract steps that MUST be implemented by subclasses
    protected abstract void checkInventory();
    protected abstract void deliverProduct();

    // Default step that CAN be overridden by subclasses
    protected double calculateTaxes() {
        System.out.println("   -> Calculating standard physical goods tax (10%)...");
        return cartTotal * 1.10; 
    }

    // Private steps: Delegated to the injected Strategy and Decorator objects
    private void processPayment(double total) {
        System.out.print("   -> Processing payment... ");
        paymentStrategy.pay(total);
    }

    private void sendNotifications() {
        System.out.println("   -> Dispatching notifications...");
        // Format the total to 2 decimal places for cleaner output
        notifier.send("Order processed successfully. Total: $" + String.format("%.2f", cartTotal));
    }
}