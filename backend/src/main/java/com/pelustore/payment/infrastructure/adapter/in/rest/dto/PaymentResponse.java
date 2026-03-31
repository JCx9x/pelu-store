package com.pelustore.payment.infrastructure.adapter.in.rest.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public record PaymentResponse(UUID id, UUID orderId, BigDecimal amount, String currency,
                               String status, String gatewayReference, LocalDateTime createdAt) {}
