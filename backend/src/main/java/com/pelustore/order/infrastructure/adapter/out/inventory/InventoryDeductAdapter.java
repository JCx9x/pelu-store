package com.pelustore.order.infrastructure.adapter.out.inventory;

import com.pelustore.inventory.application.port.in.DeductStockUseCase;
import com.pelustore.order.application.port.out.InventoryDeductPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
@RequiredArgsConstructor
public class InventoryDeductAdapter implements InventoryDeductPort {

    private final DeductStockUseCase deductStockUseCase;

    @Override
    public void deduct(UUID productId, int quantity) {
        deductStockUseCase.deduct(productId, quantity);
    }
}
