package com.pelustore.inventory.infrastructure.adapter.out.persistence;

import com.pelustore.common.domain.exception.EntityNotFoundException;
import com.pelustore.inventory.application.port.out.InventoryRepositoryPort;
import com.pelustore.inventory.domain.model.InventoryItem;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class InventoryPersistenceAdapter implements InventoryRepositoryPort {

    private final InventoryJpaRepository inventoryJpaRepository;

    @Override
    public InventoryItem save(InventoryItem item) {
        InventoryItemJpaEntity entity = toEntity(item);
        return toDomain(inventoryJpaRepository.save(entity));
    }

    @Override
    public Optional<InventoryItem> findByProductId(UUID productId) {
        return inventoryJpaRepository.findByProductId(productId).map(this::toDomain);
    }

    @Override
    public InventoryItem findByProductIdOrThrow(UUID productId) {
        return inventoryJpaRepository.findByProductId(productId)
                .map(this::toDomain)
                .orElseThrow(() -> new EntityNotFoundException("Inventario", productId));
    }

    private InventoryItem toDomain(InventoryItemJpaEntity entity) {
        return new InventoryItem(entity.getId(), entity.getProductId(), entity.getStock(), entity.getUpdatedAt());
    }

    private InventoryItemJpaEntity toEntity(InventoryItem item) {
        InventoryItemJpaEntity entity = new InventoryItemJpaEntity();
        entity.setId(item.getId());
        entity.setProductId(item.getProductId());
        entity.setStock(item.getStock());
        return entity;
    }
}
