package com.pelustore.product.application.usecase;

import com.pelustore.product.application.port.in.UpdateProductUseCase;
import com.pelustore.product.application.port.out.ProductRepositoryPort;
import com.pelustore.product.domain.exception.ProductNotFoundException;
import com.pelustore.product.domain.model.Money;
import com.pelustore.product.domain.model.Product;

import java.util.UUID;

public class UpdateProductService implements UpdateProductUseCase {

    private final ProductRepositoryPort productRepositoryPort;

    public UpdateProductService(ProductRepositoryPort productRepositoryPort) {
        this.productRepositoryPort = productRepositoryPort;
    }

    @Override
    public Product update(UUID id, UpdateProductCommand command) {
        Product product = productRepositoryPort.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));

        Money price = Money.of(command.price(), command.currency());
        product.update(command.name(), command.description(), price,
                command.categoryId(), command.imageUrls(), command.status());

        return productRepositoryPort.save(product);
    }
}
