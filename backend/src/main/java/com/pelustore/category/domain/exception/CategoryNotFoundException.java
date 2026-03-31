package com.pelustore.category.domain.exception;

import com.pelustore.common.domain.exception.EntityNotFoundException;

import java.util.UUID;

public class CategoryNotFoundException extends EntityNotFoundException {

    public CategoryNotFoundException(UUID id) {
        super("Categoría", id);
    }

    public CategoryNotFoundException(String slug) {
        super("Categoría no encontrada con slug: " + slug);
    }
}
