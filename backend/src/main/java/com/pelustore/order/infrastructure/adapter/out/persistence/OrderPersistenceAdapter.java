package com.pelustore.order.infrastructure.adapter.out.persistence;

import com.pelustore.order.application.port.out.OrderRepositoryPort;
import com.pelustore.order.domain.model.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class OrderPersistenceAdapter implements OrderRepositoryPort {

    private final OrderJpaRepository orderJpaRepository;

    @Override
    public Order save(Order order) {
        OrderJpaEntity entity = toEntity(order);
        return toDomain(orderJpaRepository.save(entity));
    }

    @Override
    public Optional<Order> findById(UUID id) {
        return orderJpaRepository.findById(id).map(this::toDomain);
    }

    @Override
    public List<Order> findByUserId(UUID userId) {
        return orderJpaRepository.findByUserId(userId).stream().map(this::toDomain).toList();
    }

    private Order toDomain(OrderJpaEntity entity) {
        List<OrderItem> items = entity.getItems().stream()
                .map(i -> new OrderItem(i.getId(), i.getProductId(), i.getProductName(), i.getUnitPrice(), i.getQuantity()))
                .toList();
        ShippingAddress address = new ShippingAddress(
                entity.getShippingStreet(), entity.getShippingCity(),
                entity.getShippingPostalCode(), entity.getShippingCountry());
        return new Order(entity.getId(), entity.getUserId(), new ArrayList<>(items),
                OrderStatus.valueOf(entity.getStatus()), address, entity.getTotal(),
                entity.getCreatedAt(), entity.getUpdatedAt());
    }

    private OrderJpaEntity toEntity(Order order) {
        OrderJpaEntity entity = new OrderJpaEntity();
        entity.setId(order.getId());
        entity.setUserId(order.getUserId());
        entity.setStatus(order.getStatus().name());
        entity.setTotal(order.getTotal());
        if (order.getShippingAddress() != null) {
            entity.setShippingStreet(order.getShippingAddress().street());
            entity.setShippingCity(order.getShippingAddress().city());
            entity.setShippingPostalCode(order.getShippingAddress().postalCode());
            entity.setShippingCountry(order.getShippingAddress().country());
        }
        for (OrderItem item : order.getItems()) {
            OrderItemJpaEntity itemEntity = new OrderItemJpaEntity();
            itemEntity.setId(item.getId());
            itemEntity.setProductId(item.getProductId());
            itemEntity.setProductName(item.getProductName());
            itemEntity.setUnitPrice(item.getUnitPrice());
            itemEntity.setQuantity(item.getQuantity());
            itemEntity.setOrder(entity);
            entity.getItems().add(itemEntity);
        }
        return entity;
    }
}
