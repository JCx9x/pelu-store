package com.pelustore.category.application.usecase;

import com.pelustore.category.application.port.in.GetCategoryUseCase;
import com.pelustore.category.application.port.out.CategoryRepositoryPort;
import com.pelustore.category.domain.exception.CategoryNotFoundException;
import com.pelustore.category.domain.model.Category;

import java.util.UUID;

public class GetCategoryService implements GetCategoryUseCase {

    private final CategoryRepositoryPort categoryRepositoryPort;

    public GetCategoryService(CategoryRepositoryPort categoryRepositoryPort) {
        this.categoryRepositoryPort = categoryRepositoryPort;
    }

    @Override
    public Category getById(UUID id) {
        return categoryRepositoryPort.findById(id)
                .orElseThrow(() -> new CategoryNotFoundException(id));
    }

    @Override
    public Category getBySlug(String slug) {
        return categoryRepositoryPort.findBySlug(slug)
                .orElseThrow(() -> new CategoryNotFoundException(slug));
    }
}
