package com.pelustore.product.application.usecase;

import com.pelustore.product.application.port.in.DeleteProductUseCase;
import com.pelustore.product.application.port.out.ProductRepositoryPort;
import com.pelustore.product.domain.exception.ProductNotFoundException;

import java.util.UUID;

public class DeleteProductService implements DeleteProductUseCase {

    private final ProductRepositoryPort productRepositoryPort;

    public DeleteProductService(ProductRepositoryPort productRepositoryPort) {
        this.productRepositoryPort = productRepositoryPort;
    }

    @Override
    public void delete(UUID id) {
        if (!productRepositoryPort.findById(id).isPresent()) {
            throw new ProductNotFoundException(id);
        }
        productRepositoryPort.deleteById(id);
    }
}
