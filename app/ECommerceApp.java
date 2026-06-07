package com.ecommerce.app;

import com.ecommerce.factory.OrderProcessorFactory;
import com.ecommerce.fulfillment.OrderFulfillment;

public class ECommerceApp {
    
    public static void main(String[] args) {
        
        System.out.println("=== SCENARIO 1: Digital Purchase via PayPal (Email + SMS) ===");
        // The user bought a $50 video game, paid with PayPal, and opted in for SMS alerts.
        OrderFulfillment digitalOrder = OrderProcessorFactory.createProcessor(
                "digital", 
                "paypal", 
                true,   // wants SMS
                false,  // needs Admin Alert
                50.00   // cart total
        );
        digitalOrder.processOrder();


        System.out.println("\n=== SCENARIO 2: High-Value Physical Purchase via Stripe (Email + Slack Alert) ===");
        // The user bought a $1000 laptop, paid with Stripe, didn't want SMS, but admin needs a Slack alert.
        OrderFulfillment physicalOrder = OrderProcessorFactory.createProcessor(
                "physical", 
                "stripe", 
                false,  // wants SMS
                true,   // needs Admin Alert
                1000.00 // cart total
        );
        physicalOrder.processOrder();
    }
}