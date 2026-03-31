package com.pelustore.payment.application.port.out;

import java.math.BigDecimal;

public interface PaymentGatewayPort {

    GatewayResult charge(BigDecimal amount, String currency, String token);

    record GatewayResult(boolean success, String reference, String errorMessage) {}
}
