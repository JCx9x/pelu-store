package com.pelustore.product.application.port.in;

import com.pelustore.product.domain.model.Product;
import com.pelustore.product.domain.model.ProductStatus;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public interface UpdateProductUseCase {

    Product update(UUID id, UpdateProductCommand command);

    record UpdateProductCommand(
            String name,
            String description,
            BigDecimal price,
            String currency,
            UUID categoryId,
            List<String> imageUrls,
            ProductStatus status
    ) {}
}
