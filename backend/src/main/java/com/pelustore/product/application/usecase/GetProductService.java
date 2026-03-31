package com.pelustore.product.application.usecase;

import com.pelustore.product.application.port.in.GetProductUseCase;
import com.pelustore.product.application.port.out.ProductRepositoryPort;
import com.pelustore.product.domain.exception.ProductNotFoundException;
import com.pelustore.product.domain.model.Product;

import java.util.UUID;

public class GetProductService implements GetProductUseCase {

    private final ProductRepositoryPort productRepositoryPort;

    public GetProductService(ProductRepositoryPort productRepositoryPort) {
        this.productRepositoryPort = productRepositoryPort;
    }

    @Override
    public Product getById(UUID id) {
        return productRepositoryPort.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));
    }

    @Override
    public Product getBySlug(String slug) {
        return productRepositoryPort.findBySlug(slug)
                .orElseThrow(() -> new ProductNotFoundException(slug));
    }
}
