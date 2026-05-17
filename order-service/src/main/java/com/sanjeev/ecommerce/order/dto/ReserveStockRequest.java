package com.sanjeev.ecommerce.order.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ReserveStockRequest {
    private Long productId;
    private Integer quantity;
}
