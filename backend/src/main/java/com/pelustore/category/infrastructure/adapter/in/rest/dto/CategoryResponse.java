package com.pelustore.category.infrastructure.adapter.in.rest.dto;

import java.util.UUID;

public record CategoryResponse(UUID id, String name, String description, String slug, boolean active) {}
