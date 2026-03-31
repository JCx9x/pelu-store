package com.pelustore.inventory.domain.exception;

import com.pelustore.common.domain.exception.BusinessRuleViolationException;

import java.util.UUID;

public class InsufficientStockException extends BusinessRuleViolationException {

    public InsufficientStockException(UUID productId, int requested, int available) {
        super("Stock insuficiente para el producto " + productId +
              ". Solicitado: " + requested + ", disponible: " + available);
    }
}
