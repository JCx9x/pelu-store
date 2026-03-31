package com.pelustore.category.infrastructure.adapter.out.persistence;

import com.pelustore.category.application.port.out.CategoryRepositoryPort;
import com.pelustore.category.domain.model.Category;
import com.pelustore.category.infrastructure.adapter.out.persistence.mapper.CategoryPersistenceMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class CategoryPersistenceAdapter implements CategoryRepositoryPort {

    private final CategoryJpaRepository categoryJpaRepository;
    private final CategoryPersistenceMapper categoryPersistenceMapper;

    @Override
    public Category save(Category category) {
        return categoryPersistenceMapper.toDomain(
                categoryJpaRepository.save(categoryPersistenceMapper.toEntity(category)));
    }

    @Override
    public Optional<Category> findById(UUID id) {
        return categoryJpaRepository.findById(id).map(categoryPersistenceMapper::toDomain);
    }

    @Override
    public Optional<Category> findBySlug(String slug) {
        return categoryJpaRepository.findBySlug(slug).map(categoryPersistenceMapper::toDomain);
    }

    @Override
    public List<Category> findAll() {
        return categoryJpaRepository.findAll().stream().map(categoryPersistenceMapper::toDomain).toList();
    }

    @Override
    public List<Category> findAllActive() {
        return categoryJpaRepository.findAllByActiveTrue().stream().map(categoryPersistenceMapper::toDomain).toList();
    }

    @Override
    public void deleteById(UUID id) {
        categoryJpaRepository.deleteById(id);
    }

    @Override
    public boolean existsBySlug(String slug) {
        return categoryJpaRepository.existsBySlug(slug);
    }
}
