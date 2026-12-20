package com.shopflow.orders.client;

import com.shopflow.orders.dto.InventoryResponse;
import com.shopflow.orders.dto.ReserveProductRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;

import java.math.BigDecimal;

@Component
@RequiredArgsConstructor
public class InventoryClient {

    private final RestClient restClient;

    public InventoryResponse reserveProduct(
            Long orderId,
            String customerName,
            String productCode,
            Integer quantity,
            BigDecimal price) {

        ReserveProductRequest request =
                new ReserveProductRequest(
                        orderId,
                        customerName,
                        price,
                        quantity);

        try {
            return restClient.post()
                    .uri("http://localhost:8082/api/inventory/products/{code}/reserve",
                            productCode)
                    .body(request)
                    .retrieve()
                    .body(InventoryResponse.class);

        } catch (HttpClientErrorException ex) {
            throw ex;
        }
    }
}