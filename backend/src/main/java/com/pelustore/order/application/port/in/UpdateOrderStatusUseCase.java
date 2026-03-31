package com.pelustore.order.application.port.in;

import com.pelustore.order.domain.model.Order;
import com.pelustore.order.domain.model.OrderStatus;

import java.util.UUID;

public interface UpdateOrderStatusUseCase {
    Order updateStatus(UUID orderId, OrderStatus newStatus);
}
