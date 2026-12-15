package checkout.model.impl;

import checkout.model.NotificationSender;

public class RecordingNotificationSender implements NotificationSender {

    private final java.util.List<String> records = new java.util.ArrayList<>();

    @Override
    public void send(String to, String message) {
        records.add("To: " + to + " | Message: " + message);
    }

    public java.util.List<String> getRecords() {
        return records;
    }
}