package com.pelustore.product.application.port.out;

import java.util.UUID;

public interface InventoryCreationPort {

    void createInventoryItem(UUID productId, int initialStock);
}
