package com.pelustore.inventory.application.port.in;

import com.pelustore.inventory.domain.model.InventoryItem;

import java.util.UUID;

public interface GetStockUseCase {
    InventoryItem getByProductId(UUID productId);
}
