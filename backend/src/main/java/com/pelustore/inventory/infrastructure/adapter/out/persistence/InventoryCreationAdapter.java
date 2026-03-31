package com.pelustore.inventory.infrastructure.adapter.out.persistence;

import com.pelustore.inventory.application.port.out.InventoryRepositoryPort;
import com.pelustore.inventory.domain.model.InventoryItem;
import com.pelustore.product.application.port.out.InventoryCreationPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
@RequiredArgsConstructor
public class InventoryCreationAdapter implements InventoryCreationPort {

    private final InventoryRepositoryPort inventoryRepositoryPort;

    @Override
    public void createInventoryItem(UUID productId, int initialStock) {
        InventoryItem item = InventoryItem.create(productId, initialStock);
        inventoryRepositoryPort.save(item);
    }
}
