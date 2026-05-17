package com.sanjeev.ecommerce.payment.consumer;

import com.sanjeev.ecommerce.payment.event.OrderCreatedEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class PaymentConsumer {

    @KafkaListener(topics = "order-created-topic", groupId = "payment-service-group")
    public void consumeOrderCreatedEvent(OrderCreatedEvent event) {
        log.info("Payment processing started for order: {}", event.getOrderId());
        log.info("Payment successful for order: {}, amount: {}", event.getOrderId(), event.getAmount());
    }
}
