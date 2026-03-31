package com.pelustore.cart.application.usecase;

import com.pelustore.cart.application.port.in.GetCartUseCase;
import com.pelustore.cart.application.port.out.CartRepositoryPort;
import com.pelustore.cart.domain.model.Cart;

import java.util.UUID;

public class GetCartService implements GetCartUseCase {

    private final CartRepositoryPort cartRepositoryPort;

    public GetCartService(CartRepositoryPort cartRepositoryPort) {
        this.cartRepositoryPort = cartRepositoryPort;
    }

    @Override
    public Cart getOrCreateForUser(UUID userId) {
        return cartRepositoryPort.findByUserId(userId)
                .orElseGet(() -> cartRepositoryPort.save(Cart.createForUser(userId)));
    }
}
