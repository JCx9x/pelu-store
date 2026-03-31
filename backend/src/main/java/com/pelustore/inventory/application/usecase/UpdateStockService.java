package com.pelustore.inventory.application.usecase;

import com.pelustore.inventory.application.port.in.UpdateStockUseCase;
import com.pelustore.inventory.application.port.out.InventoryRepositoryPort;
import com.pelustore.inventory.domain.model.InventoryItem;

import java.util.UUID;

public class UpdateStockService implements UpdateStockUseCase {

    private final InventoryRepositoryPort inventoryRepositoryPort;

    public UpdateStockService(InventoryRepositoryPort inventoryRepositoryPort) {
        this.inventoryRepositoryPort = inventoryRepositoryPort;
    }

    @Override
    public void setStock(UUID productId, int quantity) {
        InventoryItem item = inventoryRepositoryPort.findByProductIdOrThrow(productId);
        item.setStock(quantity);
        inventoryRepositoryPort.save(item);
    }
}
