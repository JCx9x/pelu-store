package com.pelustore.user.infrastructure.adapter.in.rest.dto;

import jakarta.validation.constraints.NotBlank;

public record UpdateUserRequest(
        @NotBlank(message = "El nombre es obligatorio")
        String firstName,

        @NotBlank(message = "El apellido es obligatorio")
        String lastName,

        String street,
        String city,
        String postalCode,
        String country
) {}
