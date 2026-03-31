package com.pelustore.category.application.port.in;

import com.pelustore.category.domain.model.Category;

import java.util.List;

public interface ListCategoriesUseCase {
    List<Category> listAll();
    List<Category> listActive();
}
