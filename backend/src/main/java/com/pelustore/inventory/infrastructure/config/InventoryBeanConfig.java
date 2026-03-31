package com.pelustore.inventory.infrastructure.config;

import com.pelustore.inventory.application.port.out.InventoryRepositoryPort;
import com.pelustore.inventory.application.usecase.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class InventoryBeanConfig {

    @Bean
    public GetStockService getStockService(InventoryRepositoryPort port) {
        return new GetStockService(port);
    }

    @Bean
    public DeductStockService deductStockService(InventoryRepositoryPort port) {
        return new DeductStockService(port);
    }

    @Bean
    public RestoreStockService restoreStockService(InventoryRepositoryPort port) {
        return new RestoreStockService(port);
    }

    @Bean
    public UpdateStockService updateStockService(InventoryRepositoryPort port) {
        return new UpdateStockService(port);
    }
}
