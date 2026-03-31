package com.pelustore.payment.infrastructure.adapter.in.rest;

import com.pelustore.payment.application.port.in.GetPaymentUseCase;
import com.pelustore.payment.application.port.in.ProcessPaymentUseCase;
import com.pelustore.payment.domain.model.Payment;
import com.pelustore.payment.infrastructure.adapter.in.rest.dto.PaymentResponse;
import com.pelustore.payment.infrastructure.adapter.in.rest.dto.ProcessPaymentRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final ProcessPaymentUseCase processPaymentUseCase;
    private final GetPaymentUseCase getPaymentUseCase;

    @PostMapping
    public ResponseEntity<PaymentResponse> processPayment(@Valid @RequestBody ProcessPaymentRequest request) {
        ProcessPaymentUseCase.ProcessPaymentCommand command = new ProcessPaymentUseCase.ProcessPaymentCommand(
                request.orderId(), request.amount(), request.currency(), request.paymentMethodToken());
        Payment payment = processPaymentUseCase.process(command);
        return ResponseEntity.status(HttpStatus.CREATED).body(toResponse(payment));
    }

    @GetMapping("/order/{orderId}")
    public ResponseEntity<PaymentResponse> getByOrder(@PathVariable UUID orderId) {
        return ResponseEntity.ok(toResponse(getPaymentUseCase.getByOrderId(orderId)));
    }

    private PaymentResponse toResponse(Payment p) {
        return new PaymentResponse(p.getId(), p.getOrderId(), p.getAmount(), p.getCurrency(),
                p.getStatus().name(), p.getGatewayReference(), p.getCreatedAt());
    }
}
