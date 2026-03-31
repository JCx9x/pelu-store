package com.pelustore.order.application.port.out;

import java.util.UUID;

public interface CartClearPort {
    void clearCart(UUID userId);
}
