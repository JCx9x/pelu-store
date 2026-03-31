package com.pelustore.category.application.usecase;

import com.pelustore.category.application.port.in.CreateCategoryUseCase;
import com.pelustore.category.application.port.out.CategoryRepositoryPort;
import com.pelustore.category.domain.model.Category;
import com.pelustore.common.domain.exception.BusinessRuleViolationException;

public class CreateCategoryService implements CreateCategoryUseCase {

    private final CategoryRepositoryPort categoryRepositoryPort;

    public CreateCategoryService(CategoryRepositoryPort categoryRepositoryPort) {
        this.categoryRepositoryPort = categoryRepositoryPort;
    }

    @Override
    public Category create(CreateCategoryCommand command) {
        if (categoryRepositoryPort.existsBySlug(command.slug())) {
            throw new BusinessRuleViolationException("Ya existe una categoría con el slug: " + command.slug());
        }
        Category category = Category.create(command.name(), command.description(), command.slug());
        return categoryRepositoryPort.save(category);
    }
}
