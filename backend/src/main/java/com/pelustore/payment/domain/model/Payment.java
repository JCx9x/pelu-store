package com.pelustore.payment.domain.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public class Payment {

    private UUID id;
    private UUID orderId;
    private BigDecimal amount;
    private String currency;
    private PaymentStatus status;
    private String gatewayReference;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public Payment(UUID id, UUID orderId, BigDecimal amount, String currency,
                   PaymentStatus status, String gatewayReference,
                   LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.orderId = orderId;
        this.amount = amount;
        this.currency = currency;
        this.status = status;
        this.gatewayReference = gatewayReference;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public static Payment createPending(UUID orderId, BigDecimal amount, String currency) {
        return new Payment(null, orderId, amount, currency, PaymentStatus.PENDING,
                null, LocalDateTime.now(), LocalDateTime.now());
    }

    public void complete(String gatewayRef) {
        this.status = PaymentStatus.COMPLETED;
        this.gatewayReference = gatewayRef;
        this.updatedAt = LocalDateTime.now();
    }

    public void fail() {
        this.status = PaymentStatus.FAILED;
        this.updatedAt = LocalDateTime.now();
    }

    public void refund() {
        this.status = PaymentStatus.REFUNDED;
        this.updatedAt = LocalDateTime.now();
    }

    public UUID getId() { return id; }
    public UUID getOrderId() { return orderId; }
    public BigDecimal getAmount() { return amount; }
    public String getCurrency() { return currency; }
    public PaymentStatus getStatus() { return status; }
    public String getGatewayReference() { return gatewayReference; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setId(UUID id) { this.id = id; }
}
