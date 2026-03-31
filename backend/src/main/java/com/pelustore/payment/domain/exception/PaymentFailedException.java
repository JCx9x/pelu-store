package com.pelustore.payment.domain.exception;

import com.pelustore.common.domain.exception.BusinessRuleViolationException;

public class PaymentFailedException extends BusinessRuleViolationException {
    public PaymentFailedException(String reason) {
        super("El pago ha fallado: " + reason);
    }
}
