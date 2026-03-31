package com.pelustore.category.application.usecase;

import com.pelustore.category.application.port.in.ListCategoriesUseCase;
import com.pelustore.category.application.port.out.CategoryRepositoryPort;
import com.pelustore.category.domain.model.Category;

import java.util.List;

public class ListCategoriesService implements ListCategoriesUseCase {

    private final CategoryRepositoryPort categoryRepositoryPort;

    public ListCategoriesService(CategoryRepositoryPort categoryRepositoryPort) {
        this.categoryRepositoryPort = categoryRepositoryPort;
    }

    @Override
    public List<Category> listAll() {
        return categoryRepositoryPort.findAll();
    }

    @Override
    public List<Category> listActive() {
        return categoryRepositoryPort.findAllActive();
    }
}
