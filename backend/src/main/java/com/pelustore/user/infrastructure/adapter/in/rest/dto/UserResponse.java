package com.pelustore.user.infrastructure.adapter.in.rest.dto;

import java.util.UUID;

public record UserResponse(
        UUID id,
        String firstName,
        String lastName,
        String email,
        String role,
        String street,
        String city,
        String postalCode,
        String country
) {}
