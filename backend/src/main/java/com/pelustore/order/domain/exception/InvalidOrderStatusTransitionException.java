package com.pelustore.order.domain.exception;

import com.pelustore.common.domain.exception.BusinessRuleViolationException;
import com.pelustore.order.domain.model.OrderStatus;

public class InvalidOrderStatusTransitionException extends BusinessRuleViolationException {
    public InvalidOrderStatusTransitionException(OrderStatus from, OrderStatus to) {
        super("Transición de estado inválida: " + from + " → " + to);
    }
}
