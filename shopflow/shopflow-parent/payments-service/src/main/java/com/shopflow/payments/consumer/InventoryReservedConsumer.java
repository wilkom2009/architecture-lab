package com.shopflow.payments.consumer;

import com.shopflow.payments.event.InventoryReservedEvent;
import com.shopflow.payments.service.PaymentService;
import com.shopflow.payments.service.ProcessedEventService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class InventoryReservedConsumer {

    private final PaymentService paymentService;
    private final ProcessedEventService processedEventService;

    @KafkaListener(
            topics = "inventory-reserved",
            groupId = "payments-group")
    public void consume(InventoryReservedEvent event) {

        log.info("Inventory reserved received : {} - {}",
                event.getOrderId(),
                event.getEventId());

        if (processedEventService.alreadyProcessed(event.getEventId())) {
            return;
        }

        paymentService.processPayment(event);
        processedEventService.markAsProcessed(event.getEventId());
    }
}