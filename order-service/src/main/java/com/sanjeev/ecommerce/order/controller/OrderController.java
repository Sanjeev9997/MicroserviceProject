package com.sanjeev.ecommerce.order.controller;

import com.sanjeev.ecommerce.order.dto.*;
import com.sanjeev.ecommerce.order.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    public OrderResponse createOrder(
            @RequestBody CreateOrderRequest request,
            @RequestHeader("Idempotency-Key") String idempotencyKey
    ) {
        return orderService.createOrder(request, idempotencyKey);
    }
}
