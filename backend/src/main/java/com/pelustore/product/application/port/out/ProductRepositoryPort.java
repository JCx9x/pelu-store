package com.pelustore.product.application.port.out;

import com.pelustore.product.domain.model.Product;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ProductRepositoryPort {

    Product save(Product product);

    Optional<Product> findById(UUID id);

    Optional<Product> findBySlug(String slug);

    List<Product> findAll();

    List<Product> findAllActive();

    List<Product> findByCategoryId(UUID categoryId);

    void deleteById(UUID id);

    boolean existsBySlug(String slug);
}
