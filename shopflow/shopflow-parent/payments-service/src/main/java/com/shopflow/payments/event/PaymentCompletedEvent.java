package com.shopflow.payments.event;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PaymentCompletedEvent {

    private String eventId;
    private Long orderId;
    private String customerName;
    private String productName;
    private Integer quantity;
    private BigDecimal price;

}