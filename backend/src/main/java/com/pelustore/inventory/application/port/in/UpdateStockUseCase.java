package com.pelustore.inventory.application.port.in;

import java.util.UUID;

public interface UpdateStockUseCase {
    void setStock(UUID productId, int quantity);
}
