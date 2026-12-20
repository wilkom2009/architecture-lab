package com.shopflow.inventory.event;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class InventoryReleasedEvent {

    private String eventId;
    private Long orderId;
    private String productName;
    private Integer quantity;
}