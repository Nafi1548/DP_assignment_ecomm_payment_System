package com.ecommerce.notification;

public class SMSNotifierDecorator extends NotifierDecorator {
    
    public SMSNotifierDecorator(Notifier wrappee) {
        super(wrappee);
    }

    @Override
    public void send(String message) {
        super.send(message); // Trigger previous layers first
        System.out.println("   -> 📱 SMS sent: " + message);
    }
}