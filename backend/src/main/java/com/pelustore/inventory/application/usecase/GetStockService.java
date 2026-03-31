package com.pelustore.inventory.application.usecase;

import com.pelustore.inventory.application.port.in.GetStockUseCase;
import com.pelustore.inventory.application.port.out.InventoryRepositoryPort;
import com.pelustore.inventory.domain.model.InventoryItem;

import java.util.UUID;

public class GetStockService implements GetStockUseCase {

    private final InventoryRepositoryPort inventoryRepositoryPort;

    public GetStockService(InventoryRepositoryPort inventoryRepositoryPort) {
        this.inventoryRepositoryPort = inventoryRepositoryPort;
    }

    @Override
    public InventoryItem getByProductId(UUID productId) {
        return inventoryRepositoryPort.findByProductIdOrThrow(productId);
    }
}
