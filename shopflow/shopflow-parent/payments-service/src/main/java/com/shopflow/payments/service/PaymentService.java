package com.shopflow.payments.service;

import com.shopflow.payments.event.InventoryReservedEvent;
import com.shopflow.payments.event.PaymentCompletedEvent;
import com.shopflow.payments.model.Payment;
import com.shopflow.payments.model.PaymentStatus;
import com.shopflow.payments.producer.PaymentEventProducer;
import com.shopflow.payments.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final PaymentEventProducer paymentEventProducer;

    public Payment processPayment(InventoryReservedEvent event) {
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

}