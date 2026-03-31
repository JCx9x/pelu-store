package com.pelustore.product.domain.exception;

import com.pelustore.common.domain.exception.BusinessRuleViolationException;

import java.util.UUID;

public class ProductNotAvailableException extends BusinessRuleViolationException {

    public ProductNotAvailableException(UUID productId) {
        super("El producto con id " + productId + " no está disponible");
    }
}
