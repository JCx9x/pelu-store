package com.pelustore.category.application.usecase;

import com.pelustore.category.application.port.in.DeleteCategoryUseCase;
import com.pelustore.category.application.port.out.CategoryRepositoryPort;
import com.pelustore.category.domain.exception.CategoryNotFoundException;

import java.util.UUID;

public class DeleteCategoryService implements DeleteCategoryUseCase {

    private final CategoryRepositoryPort categoryRepositoryPort;

    public DeleteCategoryService(CategoryRepositoryPort categoryRepositoryPort) {
        this.categoryRepositoryPort = categoryRepositoryPort;
    }

    @Override
    public void delete(UUID id) {
        if (categoryRepositoryPort.findById(id).isEmpty()) {
            throw new CategoryNotFoundException(id);
        }
        categoryRepositoryPort.deleteById(id);
    }
}
