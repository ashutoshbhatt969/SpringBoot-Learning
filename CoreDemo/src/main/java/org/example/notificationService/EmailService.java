package org.example.notificationService;

public class EmailService implements  NotificationService{
    public  void  SendNotification(){
        System.out.println("Email notification sent");
    }
}
