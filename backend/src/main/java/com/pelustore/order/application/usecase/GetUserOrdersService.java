package com.pelustore.order.application.usecase;

import com.pelustore.order.application.port.in.GetUserOrdersUseCase;
import com.pelustore.order.application.port.out.OrderRepositoryPort;
import com.pelustore.order.domain.model.Order;

import java.util.List;
import java.util.UUID;

public class GetUserOrdersService implements GetUserOrdersUseCase {

    private final OrderRepositoryPort orderRepositoryPort;

    public GetUserOrdersService(OrderRepositoryPort orderRepositoryPort) {
        this.orderRepositoryPort = orderRepositoryPort;
    }

    @Override
    public List<Order> getByUserId(UUID userId) {
        return orderRepositoryPort.findByUserId(userId);
    }
}
