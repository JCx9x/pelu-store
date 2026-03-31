package com.pelustore.order.infrastructure.adapter.in.rest.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public record OrderResponse(
        UUID id,
        UUID userId,
        String status,
        BigDecimal total,
        List<OrderItemResponse> items,
        String shippingStreet,
        String shippingCity,
        String shippingPostalCode,
        String shippingCountry,
        LocalDateTime createdAt
) {
    public record OrderItemResponse(UUID productId, String productName, BigDecimal unitPrice, int quantity, BigDecimal subtotal) {}
}
