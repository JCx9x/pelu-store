package com.pelustore.category.infrastructure.adapter.in.rest.dto;

import jakarta.validation.constraints.NotBlank;

public record CreateCategoryRequest(
        @NotBlank(message = "El nombre es obligatorio") String name,
        String description,
        @NotBlank(message = "El slug es obligatorio") String slug
) {}
