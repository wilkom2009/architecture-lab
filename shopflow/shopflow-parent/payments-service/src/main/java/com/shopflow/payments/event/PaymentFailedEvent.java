package com.shopflow.payments.event;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PaymentFailedEvent {

    private String eventId;
    private Long orderId;
    private String customerName;
    private String productName;
    private Integer quantity;
    private String reason;
}