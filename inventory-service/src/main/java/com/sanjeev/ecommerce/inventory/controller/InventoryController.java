package com.sanjeev.ecommerce.inventory.controller;

import com.sanjeev.ecommerce.inventory.dto.*;
import com.sanjeev.ecommerce.inventory.service.InventoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/inventory")
@RequiredArgsConstructor
public class InventoryController {

    private final InventoryService inventoryService;

    @PostMapping
    public InventoryResponse addStock(@RequestBody AddStockRequest request) {
        return inventoryService.addStock(request);
    }

    @PostMapping("/reserve")
    public String reserveStock(@RequestBody ReserveStockRequest request) {
        return inventoryService.reserveStock(request);
    }
}
