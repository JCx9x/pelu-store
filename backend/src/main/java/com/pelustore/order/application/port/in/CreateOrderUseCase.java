package com.pelustore.order.application.port.in;

import com.pelustore.order.domain.model.Order;
import com.pelustore.order.domain.model.ShippingAddress;

import java.util.UUID;

public interface CreateOrderUseCase {
    Order create(CreateOrderCommand command);
    record CreateOrderCommand(UUID userId, ShippingAddress shippingAddress) {}
}
