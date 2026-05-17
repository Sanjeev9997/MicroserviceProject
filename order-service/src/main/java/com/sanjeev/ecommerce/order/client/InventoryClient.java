package com.sanjeev.ecommerce.order.client;

import com.sanjeev.ecommerce.order.dto.ReserveStockRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
@RequiredArgsConstructor
public class InventoryClient {

    private final RestTemplate restTemplate;

    @Value("${services.inventory.url}")
    private String inventoryServiceUrl;

    public void reserveStock(ReserveStockRequest request) {
        restTemplate.postForObject(
                inventoryServiceUrl + "/api/inventory/reserve",
                request,
                String.class
        );
    }
}
