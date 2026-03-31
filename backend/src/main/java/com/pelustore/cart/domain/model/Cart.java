package com.pelustore.cart.domain.model;

import com.pelustore.cart.domain.exception.CartItemNotFoundException;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class Cart {

    private UUID id;
    private UUID userId;
    private List<CartItem> items;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public Cart(UUID id, UUID userId, List<CartItem> items,
                LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.userId = userId;
        this.items = items != null ? new ArrayList<>(items) : new ArrayList<>();
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public static Cart createForUser(UUID userId) {
        return new Cart(null, userId, new ArrayList<>(), LocalDateTime.now(), LocalDateTime.now());
    }

    public void addItem(CartItem newItem) {
        Optional<CartItem> existing = findItemByProductId(newItem.getProductId());
        if (existing.isPresent()) {
            existing.get().incrementQuantity(newItem.getQuantity());
        } else {
            items.add(newItem);
        }
        this.updatedAt = LocalDateTime.now();
    }

    public void removeItem(UUID productId) {
        CartItem item = findItemByProductId(productId)
                .orElseThrow(() -> new CartItemNotFoundException(productId));
        items.remove(item);
        this.updatedAt = LocalDateTime.now();
    }

    public void updateItemQuantity(UUID productId, int quantity) {
        if (quantity <= 0) {
            removeItem(productId);
            return;
        }
        CartItem item = findItemByProductId(productId)
                .orElseThrow(() -> new CartItemNotFoundException(productId));
        item.updateQuantity(quantity);
        this.updatedAt = LocalDateTime.now();
    }

    public BigDecimal total() {
        return items.stream()
                .map(CartItem::subtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public void clear() {
        items.clear();
        this.updatedAt = LocalDateTime.now();
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    private Optional<CartItem> findItemByProductId(UUID productId) {
        return items.stream().filter(i -> i.getProductId().equals(productId)).findFirst();
    }

    public UUID getId() { return id; }
    public UUID getUserId() { return userId; }
    public List<CartItem> getItems() { return List.copyOf(items); }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setId(UUID id) { this.id = id; }
}
