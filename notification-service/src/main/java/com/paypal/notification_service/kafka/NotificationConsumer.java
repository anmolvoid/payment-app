package com.paypal.notification_service.kafka;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class NotificationConsumer {

    @KafkaListener(topics = "payment-events", groupId = "notification-group")
    public void listen(String message) {
        System.out.println("Received message: " + message);
    }
}
