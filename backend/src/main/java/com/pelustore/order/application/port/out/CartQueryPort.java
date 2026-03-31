package com.pelustore.order.application.port.out;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface CartQueryPort {
    Optional<CartSnapshot> getCartByUserId(UUID userId);

    record CartSnapshot(List<CartItemSnapshot> items) {
        public boolean isEmpty() { return items == null || items.isEmpty(); }
    }

    record CartItemSnapshot(UUID productId, String productName, BigDecimal unitPrice, int quantity) {}
}
