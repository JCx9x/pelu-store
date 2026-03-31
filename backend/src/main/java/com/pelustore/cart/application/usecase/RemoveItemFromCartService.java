package com.pelustore.cart.application.usecase;

import com.pelustore.cart.application.port.in.RemoveItemFromCartUseCase;
import com.pelustore.cart.application.port.out.CartRepositoryPort;
import com.pelustore.cart.domain.exception.CartNotFoundException;
import com.pelustore.cart.domain.model.Cart;

import java.util.UUID;

public class RemoveItemFromCartService implements RemoveItemFromCartUseCase {

    private final CartRepositoryPort cartRepositoryPort;

    public RemoveItemFromCartService(CartRepositoryPort cartRepositoryPort) {
        this.cartRepositoryPort = cartRepositoryPort;
    }

    @Override
    public Cart removeItem(UUID userId, UUID productId) {
        Cart cart = cartRepositoryPort.findByUserId(userId)
                .orElseThrow(() -> new CartNotFoundException(userId));
        cart.removeItem(productId);
        return cartRepositoryPort.save(cart);
    }
}
