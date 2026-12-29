package com.example.microservicesss12ls02.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderCreatedEvent {
    private Long orderId;
    private String customerEmail;
    private String productName;
    private Integer quantity;
    private BigDecimal totalPrice;
}