package com.pelustore.cart.application.port.in;

import java.util.UUID;

public interface ClearCartUseCase {
    void clear(UUID userId);
}
