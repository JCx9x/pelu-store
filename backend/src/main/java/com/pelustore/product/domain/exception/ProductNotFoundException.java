package com.pelustore.product.domain.exception;

import com.pelustore.common.domain.exception.EntityNotFoundException;

import java.util.UUID;

public class ProductNotFoundException extends EntityNotFoundException {

    public ProductNotFoundException(UUID id) {
        super("Producto", id);
    }

    public ProductNotFoundException(String slug) {
        super("Producto no encontrado con slug: " + slug);
    }
}
