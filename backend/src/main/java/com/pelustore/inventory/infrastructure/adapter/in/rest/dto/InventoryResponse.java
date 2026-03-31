package com.pelustore.inventory.infrastructure.adapter.in.rest.dto;

import java.time.LocalDateTime;
import java.util.UUID;

public record InventoryResponse(UUID productId, int stock, LocalDateTime updatedAt) {}
