package com.shopflow.orders.service;

import java.util.UUID;
import com.shopflow.orders.dto.OrderRequest;
import com.shopflow.orders.dto.OrderResponse;
import com.shopflow.orders.model.Order;
import com.shopflow.orders.model.OrderStatus;
import com.shopflow.orders.mapper.OrderMapper;
import com.shopflow.orders.client.InventoryClient;
import com.shopflow.orders.repository.OrderRepository;
import com.shopflow.orders.exception.ResourceNotFoundException;
import com.shopflow.orders.producer.OrderEventProducer;
import com.shopflow.orders.event.OrderCreatedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.shopflow.orders.event.PaymentCompletedEvent;
import lombok.extern.slf4j.Slf4j;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderService {

    private final OrderRepository repository;
    private final OrderMapper mapper;
    private final InventoryClient inventoryClient;
    private final OrderEventProducer orderEventProducer;

    public List<OrderResponse> findAll() {
        return repository.findAll()
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    public OrderResponse findById(Long id) {
        Order order = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found"));

        return mapper.toResponse(order);
    }

    public OrderResponse save(OrderRequest request) {

        Order entity = mapper.toEntity(request);
        entity.setStatus(OrderStatus.CREATED);
        Order saved = repository.save(entity);

        inventoryClient.reserveProduct(
            saved.getId(),
            saved.getCustomerName(),
            saved.getProductName(),
            saved.getQuantity(),
            saved.getPrice()
        );

        saved.setStatus(OrderStatus.INVENTORY_RESERVED);
        saved = repository.save(saved);
        
        OrderCreatedEvent event = new OrderCreatedEvent(
            UUID.randomUUID().toString(),
            saved.getId(),
            saved.getCustomerName(),
            saved.getProductName(),
            saved.getQuantity(),
            saved.getPrice()
        );
        orderEventProducer.publish(event);

        return mapper.toResponse(saved);
    }

    public void markPaymentCompleted(PaymentCompletedEvent event) {

        Order order = repository.findById(event.getOrderId())
            .orElseThrow(() ->
                    new ResourceNotFoundException("Order not found : "+event.getOrderId()));
        order.setStatus(OrderStatus.CONFIRMED);

        repository.save(order);

        log.info(
            "Order {} marked as CONFIRMED",
            order.getId());
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }

}