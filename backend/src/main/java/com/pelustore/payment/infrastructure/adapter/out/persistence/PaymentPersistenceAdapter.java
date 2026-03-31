package com.pelustore.payment.infrastructure.adapter.out.persistence;

import com.pelustore.payment.application.port.out.PaymentRepositoryPort;
import com.pelustore.payment.domain.model.Payment;
import com.pelustore.payment.domain.model.PaymentStatus;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class PaymentPersistenceAdapter implements PaymentRepositoryPort {

    private final PaymentJpaRepository paymentJpaRepository;

    @Override
    public Payment save(Payment payment) {
        PaymentJpaEntity entity = toEntity(payment);
        return toDomain(paymentJpaRepository.save(entity));
    }

    @Override
    public Optional<Payment> findByOrderId(UUID orderId) {
        return paymentJpaRepository.findByOrderId(orderId).map(this::toDomain);
    }

    private Payment toDomain(PaymentJpaEntity entity) {
        return new Payment(entity.getId(), entity.getOrderId(), entity.getAmount(), entity.getCurrency(),
                PaymentStatus.valueOf(entity.getStatus()), entity.getGatewayReference(),
                entity.getCreatedAt(), entity.getUpdatedAt());
    }

    private PaymentJpaEntity toEntity(Payment payment) {
        PaymentJpaEntity entity = new PaymentJpaEntity();
        entity.setId(payment.getId());
        entity.setOrderId(payment.getOrderId());
        entity.setAmount(payment.getAmount());
        entity.setCurrency(payment.getCurrency());
        entity.setStatus(payment.getStatus().name());
        entity.setGatewayReference(payment.getGatewayReference());
        return entity;
    }
}
