package org.example;

import org.example.notificationService.NotificationService;
import org.example.notificationService.EmailService;
import org.example.notificationService.SmsService;
import org.example.notificationService.popUpNotificationService;

public class OrderService {
         NotificationService notification;

         public OrderService(){

         }

         public  OrderService(NotificationService notificationService){
             this.notification=notificationService;
         }
//   NotificationService notification= new EmailService();

    public  void placeOrder(){
        System.out.println("Order Placed");
        //actual business logic
        notification.SendNotification();

    }

    public void setNotification(NotificationService notification) {
        this.notification = notification;
    }
}
//A Class should ask what it needs,and not
//build everything itself


//IOC ->Inversion of Control
