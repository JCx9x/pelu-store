package com.pelustore.cart.application.port.out;

import com.pelustore.cart.domain.model.Cart;

import java.util.Optional;
import java.util.UUID;

public interface CartRepositoryPort {
    Cart save(Cart cart);
    Optional<Cart> findByUserId(UUID userId);
    void deleteByUserId(UUID userId);
}
