package com.pelustore.product.infrastructure.config;

import com.pelustore.product.application.port.out.InventoryCreationPort;
import com.pelustore.product.application.port.out.ProductRepositoryPort;
import com.pelustore.product.application.usecase.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ProductBeanConfig {

    @Bean
    public GetProductService getProductService(ProductRepositoryPort productRepositoryPort) {
        return new GetProductService(productRepositoryPort);
    }

    @Bean
    public ListProductsService listProductsService(ProductRepositoryPort productRepositoryPort) {
        return new ListProductsService(productRepositoryPort);
    }

    @Bean
    public CreateProductService createProductService(ProductRepositoryPort productRepositoryPort,
                                                     InventoryCreationPort inventoryCreationPort) {
        return new CreateProductService(productRepositoryPort, inventoryCreationPort);
    }

    @Bean
    public UpdateProductService updateProductService(ProductRepositoryPort productRepositoryPort) {
        return new UpdateProductService(productRepositoryPort);
    }

    @Bean
    public DeleteProductService deleteProductService(ProductRepositoryPort productRepositoryPort) {
        return new DeleteProductService(productRepositoryPort);
    }
}
