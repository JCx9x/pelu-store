package com.pelustore.payment.infrastructure.config;

import com.pelustore.payment.application.port.out.PaymentGatewayPort;
import com.pelustore.payment.application.port.out.PaymentRepositoryPort;
import com.pelustore.payment.application.usecase.GetPaymentService;
import com.pelustore.payment.application.usecase.ProcessPaymentService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class PaymentBeanConfig {

    @Bean
    public ProcessPaymentService processPaymentService(PaymentRepositoryPort paymentRepositoryPort,
                                                       PaymentGatewayPort paymentGatewayPort) {
        return new ProcessPaymentService(paymentRepositoryPort, paymentGatewayPort);
    }

    @Bean
    public GetPaymentService getPaymentService(PaymentRepositoryPort paymentRepositoryPort) {
        return new GetPaymentService(paymentRepositoryPort);
    }
}
