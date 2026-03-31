package com.pelustore.inventory.infrastructure.adapter.in.rest.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record StockAdjustmentRequest(
        @NotNull(message = "La cantidad es obligatoria")
        @Min(value = 0, message = "El stock no puede ser negativo")
        Integer quantity
) {}
