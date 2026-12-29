package com.example.microservicesss12ls02.service;

import com.example.microservicesss12ls02.dto.OrderCreatedEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class EmailConsumerService {

    @KafkaListener(topics = "order-events", groupId = "email-group")
    public void handleSendEmail(OrderCreatedEvent event) {
        System.out.println("📧 [Email-Service | group=email-group] Gửi email xác nhận đơn #"
                + event.getOrderId() + " tới: " + event.getCustomerEmail());
    }
}