package org.example.notificationService;

public class FakeEnailService implements  NotificationService{
    @Override
    public void SendNotification() {
        System.out.println("Fake Email");
    }
}
