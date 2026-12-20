package com.shopflow.inventory.dto;

import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.AllArgsConstructor;
import java.math.BigDecimal;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ReserveProductRequest {

    @NotNull
    private Long orderId;

    @NotBlank
    private String customerName;

    @NotNull
    private BigDecimal price;

    @Positive(message = "Quantity must be greater than 0")
    private Integer quantity;

}