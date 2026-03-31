package com.pelustore.order.application.port.in;

import com.pelustore.order.domain.model.Order;

import java.util.UUID;

public interface GetOrderUseCase {
    Order getById(UUID id);
}
