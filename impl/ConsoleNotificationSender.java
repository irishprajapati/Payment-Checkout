package checkout.model.impl;

import checkout.model.NotificationSender;

public class ConsoleNotificationSender implements NotificationSender {

    @Override
    public void send(String to, String message) {
        System.out.println("Sending notification to: " + to);
        System.out.println("Message: " + message);
    }
}