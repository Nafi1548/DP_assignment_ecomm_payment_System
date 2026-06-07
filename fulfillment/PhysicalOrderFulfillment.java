package com.ecommerce.fulfillment;

import com.ecommerce.notification.Notifier;
import com.ecommerce.payment.PaymentStrategy;

public class PhysicalOrderFulfillment extends OrderFulfillment {
    
    public PhysicalOrderFulfillment(PaymentStrategy paymentStrategy, Notifier notifier, double cartTotal) {
        super(paymentStrategy, notifier, cartTotal);
    }

    @Override
    protected void checkInventory() {
        System.out.println("   -> 📦 Checking warehouse shelves for physical items...");
    }

    @Override
    protected void deliverProduct() {
        System.out.println("   -> 🚚 Boxing items and handing over to shipping carrier...");
    }
}