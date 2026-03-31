package com.pelustore.auth.infrastructure.adapter.in.rest.dto;

public record LoginResponse(
        String token,
        String email,
        String role
) {}
