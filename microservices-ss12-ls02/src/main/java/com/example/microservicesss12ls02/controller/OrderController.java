package com.example.microservicesss12ls02.controller;

import com.example.microservicesss12ls02.dto.OrderCreatedEvent;
import com.example.microservicesss12ls02.service.OrderProducerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderProducerService orderProducerService;

    @PostMapping
    public ResponseEntity<String> placeOrder(@RequestBody OrderCreatedEvent event) {
        orderProducerService.createOrder(event);
        return ResponseEntity.ok("Đặt hàng thành công! Đơn hàng #" + event.getOrderId() + " đang được xử lý bất đồng bộ.");
    }
}