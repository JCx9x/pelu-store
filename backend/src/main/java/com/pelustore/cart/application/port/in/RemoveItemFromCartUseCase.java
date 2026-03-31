package com.pelustore.cart.application.port.in;

import com.pelustore.cart.domain.model.Cart;

import java.util.UUID;

public interface RemoveItemFromCartUseCase {
    Cart removeItem(UUID userId, UUID productId);
}
