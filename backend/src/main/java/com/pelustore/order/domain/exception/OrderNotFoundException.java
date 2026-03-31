package com.pelustore.order.domain.exception;

import com.pelustore.common.domain.exception.EntityNotFoundException;

import java.util.UUID;

public class OrderNotFoundException extends EntityNotFoundException {
    public OrderNotFoundException(UUID id) {
        super("Pedido", id);
    }
}
