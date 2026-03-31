package com.pelustore.inventory.application.port.in;

import java.util.UUID;

public interface RestoreStockUseCase {
    void restore(UUID productId, int quantity);
}
