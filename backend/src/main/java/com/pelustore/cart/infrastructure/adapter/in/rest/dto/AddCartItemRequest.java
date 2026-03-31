package com.pelustore.cart.infrastructure.adapter.in.rest.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record AddCartItemRequest(
        @NotNull(message = "El producto es obligatorio") UUID productId,
        @Min(value = 1, message = "La cantidad debe ser al menos 1") int quantity
) {}
