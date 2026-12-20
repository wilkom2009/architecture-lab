package com.shopflow.inventory.producer;

import com.shopflow.inventory.event.InventoryReservedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;
import lombok.extern.slf4j.Slf4j;

@Component
@RequiredArgsConstructor
@Slf4j
public class InventoryEventProducer {

    private static final String TOPIC = "inventory-reserved";
    private final KafkaTemplate<String, Object> kafkaTemplate;

    public void publish(InventoryReservedEvent event) {

        kafkaTemplate.send(TOPIC, event);
        log.info(
            "Inventory reserved for Order ID {} : {}",
            event.getOrderId(),
            event.getEventId()
        );
    }

}