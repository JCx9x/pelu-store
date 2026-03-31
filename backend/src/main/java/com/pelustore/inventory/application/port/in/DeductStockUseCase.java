package com.pelustore.inventory.application.port.in;

import java.util.UUID;

public interface DeductStockUseCase {
    void deduct(UUID productId, int quantity);
}
