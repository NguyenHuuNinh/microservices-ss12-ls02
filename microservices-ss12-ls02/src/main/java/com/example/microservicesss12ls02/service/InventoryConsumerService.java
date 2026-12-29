package com.example.microservicesss12ls02.service;

import com.example.microservicesss12ls02.dto.OrderCreatedEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class InventoryConsumerService {

    @KafkaListener(topics = "order-events", groupId = "inventory-group")
    public void handleUpdateInventory(OrderCreatedEvent event) {
        System.out.println("📦 [Inventory-Service | group=inventory-group] Trừ kho "
                + event.getQuantity() + " sản phẩm '" + event.getProductName()
                + "' cho đơn #" + event.getOrderId());
    }
}