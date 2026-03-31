package com.pelustore.product.application.port.in;

import com.pelustore.product.domain.model.Product;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public interface CreateProductUseCase {

    Product create(CreateProductCommand command);

    record CreateProductCommand(
            String name,
            String description,
            String slug,
            BigDecimal price,
            String currency,
            UUID categoryId,
            List<String> imageUrls
    ) {}
}
