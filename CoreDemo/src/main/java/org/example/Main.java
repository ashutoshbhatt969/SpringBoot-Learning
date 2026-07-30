package org.example;

import org.example.notificationService.EmailService;
import org.example.notificationService.FakeEnailService;
import org.example.notificationService.NotificationService;
import org.example.notificationService.SmsService;

public class Main {
    public static void main(String[] args) {
        NotificationService notificationService=new EmailService();
//      OrderService order=new OrderService(notificationService);
      OrderService order=new OrderService();
      order.setNotification(notificationService);
      order.placeOrder();
    }
}