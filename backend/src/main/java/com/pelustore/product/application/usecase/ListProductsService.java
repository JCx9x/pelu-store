package com.pelustore.product.application.usecase;

import com.pelustore.product.application.port.in.ListProductsUseCase;
import com.pelustore.product.application.port.out.ProductRepositoryPort;
import com.pelustore.product.domain.model.Product;

import java.util.List;
import java.util.UUID;

public class ListProductsService implements ListProductsUseCase {

    private final ProductRepositoryPort productRepositoryPort;

    public ListProductsService(ProductRepositoryPort productRepositoryPort) {
        this.productRepositoryPort = productRepositoryPort;
    }

    @Override
    public List<Product> listActive() {
        return productRepositoryPort.findAllActive();
    }

    @Override
    public List<Product> listAll() {
        return productRepositoryPort.findAll();
    }

    @Override
    public List<Product> listByCategory(UUID categoryId) {
        return productRepositoryPort.findByCategoryId(categoryId);
    }
}
