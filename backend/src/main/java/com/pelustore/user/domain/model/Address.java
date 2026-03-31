package com.pelustore.user.domain.model;

public record Address(
        String street,
        String city,
        String postalCode,
        String country
) {}
