package com.pelustore.product.infrastructure.adapter.in.rest.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public record CreateProductRequest(
        @NotBlank(message = "El nombre es obligatorio")
        String name,

        String description,

        @NotBlank(message = "El slug es obligatorio")
        String slug,

        @NotNull(message = "El precio es obligatorio")
        @DecimalMin(value = "0.01", message = "El precio debe ser mayor que 0")
        BigDecimal price,

        String currency,

        @NotNull(message = "La categoría es obligatoria")
        UUID categoryId,

        List<String> imageUrls
) {}
