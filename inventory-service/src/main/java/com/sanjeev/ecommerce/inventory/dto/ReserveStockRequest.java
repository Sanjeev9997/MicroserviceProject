package com.sanjeev.ecommerce.inventory.dto;

import lombok.Data;

@Data
public class ReserveStockRequest {
    private Long productId;
    private Integer quantity;
}
