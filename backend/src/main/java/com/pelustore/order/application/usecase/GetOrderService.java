package com.pelustore.order.application.usecase;

import com.pelustore.order.application.port.in.GetOrderUseCase;
import com.pelustore.order.application.port.out.OrderRepositoryPort;
import com.pelustore.order.domain.exception.OrderNotFoundException;
import com.pelustore.order.domain.model.Order;

import java.util.UUID;

public class GetOrderService implements GetOrderUseCase {

    private final OrderRepositoryPort orderRepositoryPort;

    public GetOrderService(OrderRepositoryPort orderRepositoryPort) {
        this.orderRepositoryPort = orderRepositoryPort;
    }

    @Override
    public Order getById(UUID id) {
        return orderRepositoryPort.findById(id)
                .orElseThrow(() -> new OrderNotFoundException(id));
    }
}
