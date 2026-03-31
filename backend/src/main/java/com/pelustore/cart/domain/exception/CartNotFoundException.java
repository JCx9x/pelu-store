package com.pelustore.cart.domain.exception;

import com.pelustore.common.domain.exception.EntityNotFoundException;

import java.util.UUID;

public class CartNotFoundException extends EntityNotFoundException {
    public CartNotFoundException(UUID userId) {
        super("Carrito no encontrado para el usuario: " + userId);
    }
}
