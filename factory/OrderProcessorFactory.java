package com.ecommerce.factory;

import com.ecommerce.fulfillment.DigitalOrderFulfillment;
import com.ecommerce.fulfillment.OrderFulfillment;
import com.ecommerce.fulfillment.PhysicalOrderFulfillment;
import com.ecommerce.notification.EmailNotifier;
import com.ecommerce.notification.Notifier;
import com.ecommerce.notification.SMSNotifierDecorator;
import com.ecommerce.notification.SlackNotifierDecorator;
import com.ecommerce.payment.PaymentStrategy;
import com.ecommerce.payment.PayPalStrategy;
import com.ecommerce.payment.StripeStrategy;

public class OrderProcessorFactory {
    
    /**
     * Builds and fully configures an OrderFulfillment pipeline based on user checkout parameters.
     */
    public static OrderFulfillment createProcessor(String orderType, String paymentMethod, boolean wantsSMS, boolean isAdminAlertNeeded, double cartTotal) {
        
        // 1. Resolve the Payment Strategy
        PaymentStrategy strategy;
        if (paymentMethod.equalsIgnoreCase("paypal")) {
            strategy = new PayPalStrategy();
        } else if (paymentMethod.equalsIgnoreCase("stripe")) {
            strategy = new StripeStrategy();
        } else {
            throw new IllegalArgumentException("Unsupported payment method: " + paymentMethod);
        }

        // 2. Build the Notification Decorator Chain
        Notifier notifier = new EmailNotifier(); // Base layer (Everyone gets an email)
        
        if (wantsSMS) {
            notifier = new SMSNotifierDecorator(notifier); // Wrap with SMS
        }
        if (isAdminAlertNeeded) {
            notifier = new SlackNotifierDecorator(notifier); // Wrap with Slack
        }

        // 3. Instantiate the specific Template and inject the dependencies
        if (orderType.equalsIgnoreCase("physical")) {
            return new PhysicalOrderFulfillment(strategy, notifier, cartTotal);
            
        } else if (orderType.equalsIgnoreCase("digital")) {
            return new DigitalOrderFulfillment(strategy, notifier, cartTotal);
            
        } else {
            throw new IllegalArgumentException("Unknown order type: " + orderType);
        }
    }
}