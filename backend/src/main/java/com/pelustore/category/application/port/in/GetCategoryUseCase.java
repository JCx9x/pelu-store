package com.pelustore.category.application.port.in;

import com.pelustore.category.domain.model.Category;

import java.util.UUID;

public interface GetCategoryUseCase {
    Category getById(UUID id);
    Category getBySlug(String slug);
}
