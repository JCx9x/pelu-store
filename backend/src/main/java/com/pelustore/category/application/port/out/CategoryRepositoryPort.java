package com.pelustore.category.application.port.out;

import com.pelustore.category.domain.model.Category;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface CategoryRepositoryPort {

    Category save(Category category);

    Optional<Category> findById(UUID id);

    Optional<Category> findBySlug(String slug);

    List<Category> findAll();

    List<Category> findAllActive();

    void deleteById(UUID id);

    boolean existsBySlug(String slug);
}
