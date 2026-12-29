package com.example.microservicesss12ls02.service;

import com.example.microservicesss12ls02.dto.OrderCreatedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OrderProducerService {

    private final KafkaTemplate<String, OrderCreatedEvent> kafkaTemplate;
    private static final String TOPIC = "order-events";

    public void createOrder(OrderCreatedEvent event) {
        System.out.println(">>> [Order-Service] Đã lưu đơn hàng #" + event.getOrderId() + " vào DB.");
        kafkaTemplate.send(TOPIC, String.valueOf(event.getOrderId()), event);
        System.out.println(">>> [Order-Service] Đã bắn OrderCreatedEvent vào topic: " + TOPIC);
    }
}