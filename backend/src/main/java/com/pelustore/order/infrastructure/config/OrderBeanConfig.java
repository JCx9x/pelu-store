package com.pelustore.order.infrastructure.config;

import com.pelustore.order.application.port.out.*;
import com.pelustore.order.application.usecase.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OrderBeanConfig {

    @Bean
    public CreateOrderService createOrderService(OrderRepositoryPort orderRepositoryPort,
                                                 CartQueryPort cartQueryPort,
                                                 CartClearPort cartClearPort,
                                                 InventoryDeductPort inventoryDeductPort) {
        return new CreateOrderService(orderRepositoryPort, cartQueryPort, cartClearPort, inventoryDeductPort);
    }

    @Bean
    public GetOrderService getOrderService(OrderRepositoryPort orderRepositoryPort) {
        return new GetOrderService(orderRepositoryPort);
    }

    @Bean
    public GetUserOrdersService getUserOrdersService(OrderRepositoryPort orderRepositoryPort) {
        return new GetUserOrdersService(orderRepositoryPort);
    }

    @Bean
    public UpdateOrderStatusService updateOrderStatusService(OrderRepositoryPort orderRepositoryPort) {
        return new UpdateOrderStatusService(orderRepositoryPort);
    }
}
