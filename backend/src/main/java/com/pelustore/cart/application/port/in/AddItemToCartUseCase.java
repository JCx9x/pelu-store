package com.pelustore.cart.application.port.in;

import com.pelustore.cart.domain.model.Cart;

import java.util.UUID;

public interface AddItemToCartUseCase {
    Cart addItem(UUID userId, AddItemCommand command);
    record AddItemCommand(UUID productId, int quantity) {}
}
