package com.pelustore.inventory.application.usecase;

import com.pelustore.inventory.application.port.in.RestoreStockUseCase;
import com.pelustore.inventory.application.port.out.InventoryRepositoryPort;
import com.pelustore.inventory.domain.model.InventoryItem;

import java.util.UUID;

public class RestoreStockService implements RestoreStockUseCase {

    private final InventoryRepositoryPort inventoryRepositoryPort;

    public RestoreStockService(InventoryRepositoryPort inventoryRepositoryPort) {
        this.inventoryRepositoryPort = inventoryRepositoryPort;
    }

    @Override
    public void restore(UUID productId, int quantity) {
        InventoryItem item = inventoryRepositoryPort.findByProductIdOrThrow(productId);
        item.restore(quantity);
        inventoryRepositoryPort.save(item);
    }
}
