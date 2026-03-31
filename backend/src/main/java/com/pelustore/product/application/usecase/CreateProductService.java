package com.pelustore.product.application.usecase;

import com.pelustore.common.domain.exception.BusinessRuleViolationException;
import com.pelustore.product.application.port.in.CreateProductUseCase;
import com.pelustore.product.application.port.out.InventoryCreationPort;
import com.pelustore.product.application.port.out.ProductRepositoryPort;
import com.pelustore.product.domain.model.Money;
import com.pelustore.product.domain.model.Product;

public class CreateProductService implements CreateProductUseCase {

    private final ProductRepositoryPort productRepositoryPort;
    private final InventoryCreationPort inventoryCreationPort;

    public CreateProductService(ProductRepositoryPort productRepositoryPort,
                                InventoryCreationPort inventoryCreationPort) {
        this.productRepositoryPort = productRepositoryPort;
        this.inventoryCreationPort = inventoryCreationPort;
    }

    @Override
    public Product create(CreateProductCommand command) {
        if (productRepositoryPort.existsBySlug(command.slug())) {
            throw new BusinessRuleViolationException("Ya existe un producto con el slug: " + command.slug());
        }

        Money price = Money.of(command.price(), command.currency());
        Product product = Product.create(command.name(), command.description(), command.slug(),
                price, command.categoryId(), command.imageUrls());

        Product saved = productRepositoryPort.save(product);
        inventoryCreationPort.createInventoryItem(saved.getId(), 0);
        return saved;
    }
}
