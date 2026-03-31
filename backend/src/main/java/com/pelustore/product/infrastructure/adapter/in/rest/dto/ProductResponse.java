package com.pelustore.product.infrastructure.adapter.in.rest.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public record ProductResponse(
        UUID id,
        String name,
        String description,
        String slug,
        BigDecimal price,
        String currency,
        String status,
        UUID categoryId,
        List<String> imageUrls,
        LocalDateTime createdAt
) {}
