package com.pelustore.order.domain.model;

import com.pelustore.order.domain.exception.InvalidOrderStatusTransitionException;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public class Order {

    private UUID id;
    private UUID userId;
    private List<OrderItem> items;
    private OrderStatus status;
    private ShippingAddress shippingAddress;
    private BigDecimal total;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public Order(UUID id, UUID userId, List<OrderItem> items, OrderStatus status,
                 ShippingAddress shippingAddress, BigDecimal total,
                 LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.userId = userId;
        this.items = items;
        this.status = status;
        this.shippingAddress = shippingAddress;
        this.total = total;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public static Order createFromItems(UUID userId, List<OrderItem> items, ShippingAddress address) {
        BigDecimal total = items.stream()
                .map(OrderItem::subtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        return new Order(null, userId, items, OrderStatus.PENDING, address, total,
                LocalDateTime.now(), LocalDateTime.now());
    }

    public boolean canTransitionTo(OrderStatus next) {
        return switch (status) {
            case PENDING -> next == OrderStatus.PAID || next == OrderStatus.CANCELLED;
            case PAID -> next == OrderStatus.SHIPPED;
            case SHIPPED -> next == OrderStatus.DELIVERED;
            default -> false;
        };
    }

    public void transitionTo(OrderStatus next) {
        if (!canTransitionTo(next)) {
            throw new InvalidOrderStatusTransitionException(status, next);
        }
        this.status = next;
        this.updatedAt = LocalDateTime.now();
    }

    public UUID getId() { return id; }
    public UUID getUserId() { return userId; }
    public List<OrderItem> getItems() { return items; }
    public OrderStatus getStatus() { return status; }
    public ShippingAddress getShippingAddress() { return shippingAddress; }
    public BigDecimal getTotal() { return total; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setId(UUID id) { this.id = id; }
}
