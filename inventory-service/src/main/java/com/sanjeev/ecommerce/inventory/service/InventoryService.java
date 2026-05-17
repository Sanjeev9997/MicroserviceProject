package com.sanjeev.ecommerce.inventory.service;

import com.sanjeev.ecommerce.inventory.dto.*;
import com.sanjeev.ecommerce.inventory.entity.Inventory;
import com.sanjeev.ecommerce.inventory.repository.InventoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class InventoryService {

    private final InventoryRepository inventoryRepository;
    private final RedisLockService redisLockService;

    public InventoryResponse addStock(AddStockRequest request) {
        Inventory inventory = Inventory.builder()
                .productId(request.getProductId())
                .availableQuantity(request.getAvailableQuantity())
                .build();

        return mapToResponse(inventoryRepository.save(inventory));
    }

    @Transactional
    public String reserveStock(ReserveStockRequest request) {
        String lockKey = "lock:product:" + request.getProductId();
        String lockValue = redisLockService.acquireLock(lockKey, 10);

        if (lockValue == null) {
            throw new RuntimeException("Product is busy. Please try again.");
        }

        try {
            Inventory inventory = inventoryRepository.findByProductId(request.getProductId())
                    .orElseThrow(() -> new RuntimeException("Inventory not found"));

            if (inventory.getAvailableQuantity() < request.getQuantity()) {
                throw new RuntimeException("Insufficient stock");
            }

            inventory.setAvailableQuantity(inventory.getAvailableQuantity() - request.getQuantity());
            inventoryRepository.save(inventory);

            return "Stock reserved successfully";
        } finally {
            redisLockService.releaseLock(lockKey, lockValue);
        }
    }

    private InventoryResponse mapToResponse(Inventory inventory) {
        return InventoryResponse.builder()
                .id(inventory.getId())
                .productId(inventory.getProductId())
                .availableQuantity(inventory.getAvailableQuantity())
                .build();
    }
}
