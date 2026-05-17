package com.sanjeev.ecommerce.order.service;

import com.sanjeev.ecommerce.order.client.InventoryClient;
import com.sanjeev.ecommerce.order.dto.*;
import com.sanjeev.ecommerce.order.entity.*;
import com.sanjeev.ecommerce.order.event.OrderCreatedEvent;
import com.sanjeev.ecommerce.order.producer.OrderEventProducer;
import com.sanjeev.ecommerce.order.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final InventoryClient inventoryClient;
    private final OrderEventProducer orderEventProducer;

    public OrderResponse createOrder(CreateOrderRequest request, String idempotencyKey) {
        Order order = orderRepository.findByIdempotencyKey(idempotencyKey)
                .orElseGet(() -> processNewOrder(request, idempotencyKey));

        return mapToResponse(order);
    }

    private Order processNewOrder(CreateOrderRequest request, String idempotencyKey) {
        inventoryClient.reserveStock(new ReserveStockRequest(
                request.getProductId(),
                request.getQuantity()
        ));

        Order savedOrder = orderRepository.save(Order.builder()
                .customerEmail(request.getCustomerEmail())
                .productId(request.getProductId())
                .quantity(request.getQuantity())
                .totalAmount(request.getTotalAmount())
                .status(OrderStatus.PENDING)
                .idempotencyKey(idempotencyKey)
                .createdAt(LocalDateTime.now())
                .build());

        orderEventProducer.publishOrderCreatedEvent(OrderCreatedEvent.builder()
                .orderId(savedOrder.getId())
                .customerEmail(savedOrder.getCustomerEmail())
                .amount(savedOrder.getTotalAmount())
                .build());

        return savedOrder;
    }

    private OrderResponse mapToResponse(Order order) {
        return OrderResponse.builder()
                .id(order.getId())
                .customerEmail(order.getCustomerEmail())
                .productId(order.getProductId())
                .quantity(order.getQuantity())
                .totalAmount(order.getTotalAmount())
                .status(order.getStatus())
                .idempotencyKey(order.getIdempotencyKey())
                .createdAt(order.getCreatedAt())
                .build();
    }
}
