package com.pelustore.payment.application.usecase;

import com.pelustore.payment.application.port.in.ProcessPaymentUseCase;
import com.pelustore.payment.application.port.out.PaymentGatewayPort;
import com.pelustore.payment.application.port.out.PaymentRepositoryPort;
import com.pelustore.payment.domain.exception.PaymentFailedException;
import com.pelustore.payment.domain.model.Payment;

public class ProcessPaymentService implements ProcessPaymentUseCase {

    private final PaymentRepositoryPort paymentRepositoryPort;
    private final PaymentGatewayPort paymentGatewayPort;

    public ProcessPaymentService(PaymentRepositoryPort paymentRepositoryPort,
                                 PaymentGatewayPort paymentGatewayPort) {
        this.paymentRepositoryPort = paymentRepositoryPort;
        this.paymentGatewayPort = paymentGatewayPort;
    }

    @Override
    public Payment process(ProcessPaymentCommand command) {
        Payment payment = Payment.createPending(command.orderId(), command.amount(), command.currency());
        payment = paymentRepositoryPort.save(payment);

        PaymentGatewayPort.GatewayResult result = paymentGatewayPort.charge(
                command.amount(), command.currency(), command.paymentMethodToken());

        if (result.success()) {
            payment.complete(result.reference());
        } else {
            payment.fail();
            paymentRepositoryPort.save(payment);
            throw new PaymentFailedException(result.errorMessage());
        }

        return paymentRepositoryPort.save(payment);
    }
}
