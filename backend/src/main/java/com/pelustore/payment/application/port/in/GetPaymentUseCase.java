package com.pelustore.payment.application.port.in;

import com.pelustore.payment.domain.model.Payment;

import java.util.UUID;

public interface GetPaymentUseCase {
    Payment getByOrderId(UUID orderId);
}
