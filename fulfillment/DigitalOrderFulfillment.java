package com.ecommerce.fulfillment;

import com.ecommerce.notification.Notifier;
import com.ecommerce.payment.PaymentStrategy;

public class DigitalOrderFulfillment extends OrderFulfillment {
    
    public DigitalOrderFulfillment(PaymentStrategy paymentStrategy, Notifier notifier, double cartTotal) {
        super(paymentStrategy, notifier, cartTotal);
    }

    @Override
    protected void checkInventory() {
        System.out.println("   -> 🌐 Verifying server capacity and file integrity for download...");
    }

    @Override
    protected double calculateTaxes() {
        System.out.println("   -> Calculating digital goods tax (0% in this region)...");
        return cartTotal; // No tax applied
    }

    @Override
    protected void deliverProduct() {
        System.out.println("   -> 🔗 Generating unique secure download link and attaching to account...");
    }
}