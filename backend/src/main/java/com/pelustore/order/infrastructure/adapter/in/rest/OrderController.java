package com.pelustore.order.infrastructure.adapter.in.rest;

import com.pelustore.order.application.port.in.*;
import com.pelustore.order.domain.model.Order;
import com.pelustore.order.domain.model.ShippingAddress;
import com.pelustore.order.infrastructure.adapter.in.rest.dto.CreateOrderRequest;
import com.pelustore.order.infrastructure.adapter.in.rest.dto.OrderResponse;
import com.pelustore.order.infrastructure.adapter.in.rest.dto.UpdateOrderStatusRequest;
import com.pelustore.user.application.port.in.GetUserUseCase;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/orders")
@RequiredArgsConstructor
public class OrderController {

    private final CreateOrderUseCase createOrderUseCase;
    private final GetOrderUseCase getOrderUseCase;
    private final GetUserOrdersUseCase getUserOrdersUseCase;
    private final UpdateOrderStatusUseCase updateOrderStatusUseCase;
    private final GetUserUseCase getUserUseCase;

    @PostMapping
    public ResponseEntity<OrderResponse> create(@AuthenticationPrincipal UserDetails userDetails,
                                                @Valid @RequestBody CreateOrderRequest request) {
        UUID userId = resolveUserId(userDetails);
        ShippingAddress address = new ShippingAddress(request.street(), request.city(),
                request.postalCode(), request.country());
        Order order = createOrderUseCase.create(new CreateOrderUseCase.CreateOrderCommand(userId, address));
        return ResponseEntity.status(HttpStatus.CREATED).body(toResponse(order));
    }

    @GetMapping("/my")
    public ResponseEntity<List<OrderResponse>> getMyOrders(@AuthenticationPrincipal UserDetails userDetails) {
        UUID userId = resolveUserId(userDetails);
        List<OrderResponse> orders = getUserOrdersUseCase.getByUserId(userId).stream()
                .map(this::toResponse).toList();
        return ResponseEntity.ok(orders);
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrderResponse> getById(@PathVariable UUID id) {
        return ResponseEntity.ok(toResponse(getOrderUseCase.getById(id)));
    }

    @PutMapping("/{id}/status")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<OrderResponse> updateStatus(@PathVariable UUID id,
                                                      @Valid @RequestBody UpdateOrderStatusRequest request) {
        Order order = updateOrderStatusUseCase.updateStatus(id, request.status());
        return ResponseEntity.ok(toResponse(order));
    }

    private UUID resolveUserId(UserDetails userDetails) {
        return getUserUseCase.getByEmail(userDetails.getUsername()).getId();
    }

    private OrderResponse toResponse(Order order) {
        var items = order.getItems().stream()
                .map(i -> new OrderResponse.OrderItemResponse(
                        i.getProductId(), i.getProductName(), i.getUnitPrice(), i.getQuantity(), i.subtotal()))
                .toList();
        return new OrderResponse(
                order.getId(), order.getUserId(), order.getStatus().name(), order.getTotal(), items,
                order.getShippingAddress() != null ? order.getShippingAddress().street() : null,
                order.getShippingAddress() != null ? order.getShippingAddress().city() : null,
                order.getShippingAddress() != null ? order.getShippingAddress().postalCode() : null,
                order.getShippingAddress() != null ? order.getShippingAddress().country() : null,
                order.getCreatedAt());
    }
}
