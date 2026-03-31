package com.pelustore.payment.application.port.in;

import com.pelustore.payment.domain.model.Payment;

import java.math.BigDecimal;
import java.util.UUID;

public interface ProcessPaymentUseCase {
    Payment process(ProcessPaymentCommand command);
    record ProcessPaymentCommand(UUID orderId, BigDecimal amount, String currency, String paymentMethodToken) {}
}
