package com.sanjeev.ecommerce.order.event;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderCreatedEvent {
    private Long orderId;
    private String customerEmail;
    private BigDecimal amount;
}
