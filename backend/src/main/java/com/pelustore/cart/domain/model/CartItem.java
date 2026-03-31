package com.pelustore.cart.domain.model;

import java.math.BigDecimal;
import java.util.UUID;

public class CartItem {

    private UUID id;
    private UUID productId;
    private String productName;
    private BigDecimal unitPrice;
    private int quantity;

    public CartItem(UUID id, UUID productId, String productName, BigDecimal unitPrice, int quantity) {
        this.id = id;
        this.productId = productId;
        this.productName = productName;
        this.unitPrice = unitPrice;
        this.quantity = quantity;
    }

    public static CartItem create(UUID productId, String productName, BigDecimal unitPrice, int quantity) {
        return new CartItem(null, productId, productName, unitPrice, quantity);
    }

    public void updateQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void incrementQuantity(int amount) {
        this.quantity += amount;
    }

    public BigDecimal subtotal() {
        return unitPrice.multiply(BigDecimal.valueOf(quantity));
    }

    public UUID getId() { return id; }
    public UUID getProductId() { return productId; }
    public String getProductName() { return productName; }
    public BigDecimal getUnitPrice() { return unitPrice; }
    public int getQuantity() { return quantity; }
    public void setId(UUID id) { this.id = id; }
}
