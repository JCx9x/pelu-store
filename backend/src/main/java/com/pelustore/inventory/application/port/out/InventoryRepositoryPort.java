package com.pelustore.inventory.application.port.out;

import com.pelustore.inventory.domain.model.InventoryItem;

import java.util.Optional;
import java.util.UUID;

public interface InventoryRepositoryPort {

    InventoryItem save(InventoryItem item);

    Optional<InventoryItem> findByProductId(UUID productId);

    InventoryItem findByProductIdOrThrow(UUID productId);
}
