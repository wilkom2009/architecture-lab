package com.shopflow.payments.service;

import com.shopflow.payments.event.InventoryReservedEvent;
import com.shopflow.payments.event.PaymentCompletedEvent;
import com.shopflow.payments.event.PaymentFailedEvent;
import com.shopflow.payments.model.Payment;
import com.shopflow.payments.model.PaymentStatus;
import com.shopflow.payments.producer.PaymentEventProducer;
import com.shopflow.payments.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class PaymentService {

    private static final BigDecimal PAYMENT_LIMIT =
            BigDecimal.valueOf(2000);

    private final PaymentRepository paymentRepository;
    private final PaymentEventProducer paymentEventProducer;

    public Payment processPayment(InventoryReservedEvent event) {
        // for tests purpose
        if (event.getPrice().compareTo(PAYMENT_LIMIT) > 0) {
            return rejectPayment(
                    event,
                    "Payment gateway rejected amount greater than 2000"
            );
        }

        Payment payment = Payment.builder()
                .orderId(event.getOrderId())
                .amount(event.getPrice())
                .status(PaymentStatus.COMPLETED)
                .paymentDate(LocalDateTime.now())
                .build();

        Payment saved = paymentRepository.save(payment);

        PaymentCompletedEvent completedEvent =
                new PaymentCompletedEvent(
                        UUID.randomUUID().toString(),
                        event.getOrderId(),
                        event.getCustomerName(),
                        event.getProductName(),
                        event.getQuantity(),
                        event.getPrice()
                );

        paymentEventProducer.publishCompleted(completedEvent);

        log.info(
                "Payment saved with id {} and status COMPLETED",
                saved.getId()
        );

        return saved;
    }

    private Payment rejectPayment(
            InventoryReservedEvent event,
            String reason
    ) {

        Payment payment = Payment.builder()
                .orderId(event.getOrderId())
                .amount(event.getPrice())
                .status(PaymentStatus.FAILED)
                .paymentDate(LocalDateTime.now())
                .build();

        Payment saved = paymentRepository.save(payment);

        PaymentFailedEvent failedEvent =
                new PaymentFailedEvent(
                        UUID.randomUUID().toString(),
                        event.getOrderId(),
                        event.getCustomerName(),
                        event.getProductName(),
                        event.getQuantity(),
                        reason
                );

        paymentEventProducer.publishFailed(failedEvent);

        log.warn(
                "Payment saved with id {} and status FAILED",
                saved.getId()
        );

        return saved;
    }
}