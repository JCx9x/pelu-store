package com.pelustore.order.infrastructure.adapter.out.cart;

import com.pelustore.cart.infrastructure.adapter.out.persistence.CartJpaRepository;
import com.pelustore.order.application.port.out.CartQueryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class CartQueryAdapter implements CartQueryPort {

    private final CartJpaRepository cartJpaRepository;

    @Override
    public Optional<CartSnapshot> getCartByUserId(UUID userId) {
        return cartJpaRepository.findByUserId(userId)
                .map(cart -> {
                    var items = cart.getItems().stream()
                            .map(i -> new CartItemSnapshot(i.getProductId(), i.getProductName(),
                                    i.getUnitPrice(), i.getQuantity()))
                            .toList();
                    return new CartSnapshot(items);
                });
    }
}
