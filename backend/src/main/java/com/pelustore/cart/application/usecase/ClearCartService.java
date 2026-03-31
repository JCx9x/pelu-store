package com.pelustore.cart.application.usecase;

import com.pelustore.cart.application.port.in.ClearCartUseCase;
import com.pelustore.cart.application.port.out.CartRepositoryPort;
import com.pelustore.cart.domain.model.Cart;

import java.util.UUID;

public class ClearCartService implements ClearCartUseCase {

    private final CartRepositoryPort cartRepositoryPort;

    public ClearCartService(CartRepositoryPort cartRepositoryPort) {
        this.cartRepositoryPort = cartRepositoryPort;
    }

    @Override
    public void clear(UUID userId) {
        cartRepositoryPort.findByUserId(userId).ifPresent(cart -> {
            cart.clear();
            cartRepositoryPort.save(cart);
        });
    }
}
