package com.pelustore.inventory.domain.model;

import com.pelustore.inventory.domain.exception.InsufficientStockException;

import java.time.LocalDateTime;
import java.util.UUID;

public class InventoryItem {

    private UUID id;
    private UUID productId;
    private int stock;
    private LocalDateTime updatedAt;

    public InventoryItem(UUID id, UUID productId, int stock, LocalDateTime updatedAt) {
        this.id = id;
        this.productId = productId;
        this.stock = stock;
        this.updatedAt = updatedAt;
    }

    public static InventoryItem create(UUID productId, int initialStock) {
        return new InventoryItem(null, productId, initialStock, LocalDateTime.now());
    }

    public void deduct(int quantity) {
        if (!hasStock(quantity)) {
            throw new InsufficientStockException(productId, quantity, stock);
        }
        this.stock -= quantity;
        this.updatedAt = LocalDateTime.now();
    }

    public void restore(int quantity) {
        this.stock += quantity;
        this.updatedAt = LocalDateTime.now();
    }

    public void setStock(int quantity) {
        this.stock = quantity;
        this.updatedAt = LocalDateTime.now();
    }

    public boolean hasStock(int quantity) {
        return this.stock >= quantity;
    }

    public UUID getId() { return id; }
    public UUID getProductId() { return productId; }
    public int getStock() { return stock; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setId(UUID id) { this.id = id; }
}
