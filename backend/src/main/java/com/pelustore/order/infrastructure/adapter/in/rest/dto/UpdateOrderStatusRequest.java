package com.pelustore.order.infrastructure.adapter.in.rest.dto;

import com.pelustore.order.domain.model.OrderStatus;
import jakarta.validation.constraints.NotNull;

public record UpdateOrderStatusRequest(@NotNull OrderStatus status) {}
