package com.pelustore.payment.infrastructure.adapter.out.gateway;

import com.pelustore.payment.application.port.out.PaymentGatewayPort;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.UUID;

/**
 * Implementación fake del gateway de pago.
 * Sustituir por StripePaymentGatewayAdapter cuando se integre Stripe.
 */
@Slf4j
@Component
public class FakePaymentGatewayAdapter implements PaymentGatewayPort {

    @Override
    public GatewayResult charge(BigDecimal amount, String currency, String token) {
        String reference = "FAKE-" + UUID.randomUUID();
        log.info("Fake payment procesado: {} {} — referencia: {}", amount, currency, reference);
        return new GatewayResult(true, reference, null);
    }
}
