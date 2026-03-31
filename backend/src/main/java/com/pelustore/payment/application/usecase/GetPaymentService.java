package com.pelustore.payment.application.usecase;

import com.pelustore.common.domain.exception.EntityNotFoundException;
import com.pelustore.payment.application.port.in.GetPaymentUseCase;
import com.pelustore.payment.application.port.out.PaymentRepositoryPort;
import com.pelustore.payment.domain.model.Payment;

import java.util.UUID;

public class GetPaymentService implements GetPaymentUseCase {

    private final PaymentRepositoryPort paymentRepositoryPort;

    public GetPaymentService(PaymentRepositoryPort paymentRepositoryPort) {
        this.paymentRepositoryPort = paymentRepositoryPort;
    }

    @Override
    public Payment getByOrderId(UUID orderId) {
        return paymentRepositoryPort.findByOrderId(orderId)
                .orElseThrow(() -> new EntityNotFoundException("Pago para pedido", orderId));
    }
}
