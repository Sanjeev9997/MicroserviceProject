package com.sanjeev.ecommerce.inventory.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class InventoryResponse {
    private Long id;
    private Long productId;
    private Integer availableQuantity;
}
