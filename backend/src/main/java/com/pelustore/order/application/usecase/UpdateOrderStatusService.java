package com.pelustore.order.application.usecase;

import com.pelustore.order.application.port.in.UpdateOrderStatusUseCase;
import com.pelustore.order.application.port.out.OrderRepositoryPort;
import com.pelustore.order.domain.exception.OrderNotFoundException;
import com.pelustore.order.domain.model.Order;
import com.pelustore.order.domain.model.OrderStatus;

import java.util.UUID;

public class UpdateOrderStatusService implements UpdateOrderStatusUseCase {

    private final OrderRepositoryPort orderRepositoryPort;

    public UpdateOrderStatusService(OrderRepositoryPort orderRepositoryPort) {
        this.orderRepositoryPort = orderRepositoryPort;
    }

    @Override
    public Order updateStatus(UUID orderId, OrderStatus newStatus) {
        Order order = orderRepositoryPort.findById(orderId)
                .orElseThrow(() -> new OrderNotFoundException(orderId));
        order.transitionTo(newStatus);
        return orderRepositoryPort.save(order);
    }
}
