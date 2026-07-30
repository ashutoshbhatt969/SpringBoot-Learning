package org.example.notificationService;

public class SmsService implements NotificationService {

    @Override
    public void SendNotification() {
        System.out.println("Sms Notification send");
    }
}
