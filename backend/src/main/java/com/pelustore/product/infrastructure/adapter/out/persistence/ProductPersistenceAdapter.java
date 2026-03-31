package com.pelustore.product.infrastructure.adapter.out.persistence;

import com.pelustore.product.application.port.out.ProductRepositoryPort;
import com.pelustore.product.domain.model.Product;
import com.pelustore.product.domain.model.ProductStatus;
import com.pelustore.product.infrastructure.adapter.out.persistence.mapper.ProductPersistenceMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class ProductPersistenceAdapter implements ProductRepositoryPort {

    private final ProductJpaRepository productJpaRepository;
    private final ProductPersistenceMapper productPersistenceMapper;

    @Override
    public Product save(Product product) {
        ProductJpaEntity entity = productPersistenceMapper.toEntity(product);
        return productPersistenceMapper.toDomain(productJpaRepository.save(entity));
    }

    @Override
    public Optional<Product> findById(UUID id) {
        return productJpaRepository.findById(id)
                .map(productPersistenceMapper::toDomain);
    }

    @Override
    public Optional<Product> findBySlug(String slug) {
        return productJpaRepository.findBySlug(slug)
                .map(productPersistenceMapper::toDomain);
    }

    @Override
    public List<Product> findAll() {
        return productJpaRepository.findAll().stream()
                .map(productPersistenceMapper::toDomain)
                .toList();
    }

    @Override
    public List<Product> findAllActive() {
        return productJpaRepository.findAllByStatus(ProductStatus.ACTIVE.name()).stream()
                .map(productPersistenceMapper::toDomain)
                .toList();
    }

    @Override
    public List<Product> findByCategoryId(UUID categoryId) {
        return productJpaRepository.findByCategoryId(categoryId).stream()
                .map(productPersistenceMapper::toDomain)
                .toList();
    }

    @Override
    public void deleteById(UUID id) {
        productJpaRepository.deleteById(id);
    }

    @Override
    public boolean existsBySlug(String slug) {
        return productJpaRepository.existsBySlug(slug);
    }
}
