package com.shopflow.payments.producer;

import com.shopflow.payments.event.PaymentCompletedEvent;
import com.shopflow.payments.event.PaymentFailedEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class PaymentEventProducer {

    private static final String PAYMENT_COMPLETED_TOPIC =
            "payment-completed";

    private static final String PAYMENT_FAILED_TOPIC =
            "payment-failed";

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public void publishCompleted(PaymentCompletedEvent event) {

        kafkaTemplate.send(
                PAYMENT_COMPLETED_TOPIC,
                event.getOrderId().toString(),
                event
        );

        log.info(
                "Payment completed for Order {} - Event {}",
                event.getOrderId(),
                event.getEventId()
        );
    }

    public void publishFailed(PaymentFailedEvent event) {

        kafkaTemplate.send(
                PAYMENT_FAILED_TOPIC,
                event.getOrderId().toString(),
                event
        );

        log.warn(
                "Payment failed for Order {} - Event {} - Reason: {}",
                event.getOrderId(),
                event.getEventId(),
                event.getReason()
        );
    }
}