package com.pelustore.product.application.port.in;

import com.pelustore.product.domain.model.Product;

import java.util.UUID;

public interface GetProductUseCase {

    Product getById(UUID id);

    Product getBySlug(String slug);
}
