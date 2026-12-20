package com.shopflow.orders.consumer;

import com.shopflow.orders.event.PaymentCompletedEvent;
import com.shopflow.orders.service.OrderService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class PaymentCompletedConsumer {

    private final OrderService orderService;

    @KafkaListener(
            topics = "payment-completed",
            groupId = "orders-group")
    public void consume(PaymentCompletedEvent event) {

        log.info(
                "Payment completed received : Order {} - Event {}",
                event.getOrderId(),
                event.getEventId());

        orderService.markPaymentCompleted(event);
    }
}