package com.ecommerce.notification;

public class EmailNotifier implements Notifier {
    
    @Override
    public void send(String message) {
        System.out.println("   -> 📧 EMAIL sent: " + message);
    }
}