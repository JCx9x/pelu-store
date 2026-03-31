package com.pelustore.cart.domain.exception;

import com.pelustore.common.domain.exception.EntityNotFoundException;

import java.util.UUID;

public class CartItemNotFoundException extends EntityNotFoundException {
    public CartItemNotFoundException(UUID productId) {
        super("Producto " + productId + " no encontrado en el carrito");
    }
}
