package com.pelustore.cart.application.usecase;

import com.pelustore.cart.application.port.in.UpdateCartItemUseCase;
import com.pelustore.cart.application.port.out.CartRepositoryPort;
import com.pelustore.cart.domain.exception.CartNotFoundException;
import com.pelustore.cart.domain.model.Cart;

import java.util.UUID;

public class UpdateCartItemService implements UpdateCartItemUseCase {

    private final CartRepositoryPort cartRepositoryPort;

    public UpdateCartItemService(CartRepositoryPort cartRepositoryPort) {
        this.cartRepositoryPort = cartRepositoryPort;
    }

    @Override
    public Cart updateQuantity(UUID userId, UUID productId, int quantity) {
        Cart cart = cartRepositoryPort.findByUserId(userId)
                .orElseThrow(() -> new CartNotFoundException(userId));
        cart.updateItemQuantity(productId, quantity);
        return cartRepositoryPort.save(cart);
    }
}
