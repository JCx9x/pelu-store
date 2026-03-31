package com.pelustore.inventory.application.usecase;

import com.pelustore.inventory.application.port.in.DeductStockUseCase;
import com.pelustore.inventory.application.port.out.InventoryRepositoryPort;
import com.pelustore.inventory.domain.model.InventoryItem;

import java.util.UUID;

public class DeductStockService implements DeductStockUseCase {

    private final InventoryRepositoryPort inventoryRepositoryPort;

    public DeductStockService(InventoryRepositoryPort inventoryRepositoryPort) {
        this.inventoryRepositoryPort = inventoryRepositoryPort;
    }

    @Override
    public void deduct(UUID productId, int quantity) {
        InventoryItem item = inventoryRepositoryPort.findByProductIdOrThrow(productId);
        item.deduct(quantity);
        inventoryRepositoryPort.save(item);
    }
}
