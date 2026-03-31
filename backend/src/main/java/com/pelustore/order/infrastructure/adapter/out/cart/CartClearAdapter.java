package com.pelustore.order.infrastructure.adapter.out.cart;

import com.pelustore.cart.application.port.in.ClearCartUseCase;
import com.pelustore.order.application.port.out.CartClearPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
@RequiredArgsConstructor
public class CartClearAdapter implements CartClearPort {

    private final ClearCartUseCase clearCartUseCase;

    @Override
    public void clearCart(UUID userId) {
        clearCartUseCase.clear(userId);
    }
}
