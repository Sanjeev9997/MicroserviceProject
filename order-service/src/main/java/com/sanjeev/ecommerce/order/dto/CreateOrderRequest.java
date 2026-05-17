package com.sanjeev.ecommerce.order.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class CreateOrderRequest {
    private String customerEmail;
    private Long productId;
    private Integer quantity;
    private BigDecimal totalAmount;
}
