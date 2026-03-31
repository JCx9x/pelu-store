package com.pelustore.order.infrastructure.adapter.in.rest.dto;

import jakarta.validation.constraints.NotBlank;

public record CreateOrderRequest(
        @NotBlank(message = "La calle es obligatoria") String street,
        @NotBlank(message = "La ciudad es obligatoria") String city,
        @NotBlank(message = "El código postal es obligatorio") String postalCode,
        @NotBlank(message = "El país es obligatorio") String country
) {}
