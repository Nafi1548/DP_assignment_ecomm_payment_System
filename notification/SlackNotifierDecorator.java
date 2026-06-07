package com.ecommerce.notification;

public class SlackNotifierDecorator extends NotifierDecorator {
    
    public SlackNotifierDecorator(Notifier wrappee) {
        super(wrappee);
    }

    @Override
    public void send(String message) {
        super.send(message); // Trigger previous layers first
        System.out.println("   -> 💬 SLACK alert sent to admin channel: " + message);
    }
}