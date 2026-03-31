package com.pelustore.product.infrastructure.adapter.out.persistence;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ProductJpaRepository extends JpaRepository<ProductJpaEntity, UUID> {

    Optional<ProductJpaEntity> findBySlug(String slug);

    List<ProductJpaEntity> findAllByStatus(String status);

    List<ProductJpaEntity> findByCategoryId(UUID categoryId);

    boolean existsBySlug(String slug);
}
