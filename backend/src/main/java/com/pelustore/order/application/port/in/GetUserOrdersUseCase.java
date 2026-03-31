package com.pelustore.order.application.port.in;

import com.pelustore.order.domain.model.Order;

import java.util.List;
import java.util.UUID;

public interface GetUserOrdersUseCase {
    List<Order> getByUserId(UUID userId);
}
