package com.pelustore.cart.application.port.in;

import com.pelustore.cart.domain.model.Cart;

import java.util.UUID;

public interface UpdateCartItemUseCase {
    Cart updateQuantity(UUID userId, UUID productId, int quantity);
}
