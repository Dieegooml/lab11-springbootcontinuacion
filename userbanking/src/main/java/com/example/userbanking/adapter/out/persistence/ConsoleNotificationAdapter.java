package com.example.userbanking.adapter.out.persistence;

import org.springframework.stereotype.Component;
import com.example.userbanking.application.port.out.NotificationPort;

@Component
public class ConsoleNotificationAdapter implements NotificationPort {
    @Override 
    public void sendNotification(String message) {
        System.out.println("Notificacion: " + message);
    }
}
