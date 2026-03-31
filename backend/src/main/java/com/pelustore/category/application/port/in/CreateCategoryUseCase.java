package com.pelustore.category.application.port.in;

import com.pelustore.category.domain.model.Category;

public interface CreateCategoryUseCase {
    Category create(CreateCategoryCommand command);
    record CreateCategoryCommand(String name, String description, String slug) {}
}
