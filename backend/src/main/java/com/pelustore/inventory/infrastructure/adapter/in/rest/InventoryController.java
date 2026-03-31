package com.pelustore.inventory.infrastructure.adapter.in.rest;

import com.pelustore.inventory.application.port.in.GetStockUseCase;
import com.pelustore.inventory.application.port.in.UpdateStockUseCase;
import com.pelustore.inventory.domain.model.InventoryItem;
import com.pelustore.inventory.infrastructure.adapter.in.rest.dto.InventoryResponse;
import com.pelustore.inventory.infrastructure.adapter.in.rest.dto.StockAdjustmentRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/inventory")
@RequiredArgsConstructor
public class InventoryController {

    private final GetStockUseCase getStockUseCase;
    private final UpdateStockUseCase updateStockUseCase;

    @GetMapping("/{productId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<InventoryResponse> getStock(@PathVariable UUID productId) {
        InventoryItem item = getStockUseCase.getByProductId(productId);
        return ResponseEntity.ok(new InventoryResponse(item.getProductId(), item.getStock(), item.getUpdatedAt()));
    }

    @PutMapping("/{productId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<InventoryResponse> updateStock(@PathVariable UUID productId,
                                                         @Valid @RequestBody StockAdjustmentRequest request) {
        updateStockUseCase.setStock(productId, request.quantity());
        InventoryItem item = getStockUseCase.getByProductId(productId);
        return ResponseEntity.ok(new InventoryResponse(item.getProductId(), item.getStock(), item.getUpdatedAt()));
    }
}
