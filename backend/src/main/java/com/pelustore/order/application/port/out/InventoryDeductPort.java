package com.pelustore.order.application.port.out;

import java.util.UUID;

public interface InventoryDeductPort {
    void deduct(UUID productId, int quantity);
}
