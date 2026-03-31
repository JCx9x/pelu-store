package com.pelustore.cart.infrastructure.adapter.in.rest;

import com.pelustore.cart.application.port.in.*;
import com.pelustore.cart.domain.model.Cart;
import com.pelustore.cart.infrastructure.adapter.in.rest.dto.AddCartItemRequest;
import com.pelustore.cart.infrastructure.adapter.in.rest.dto.CartResponse;
import com.pelustore.cart.infrastructure.adapter.in.rest.dto.UpdateCartItemRequest;
import com.pelustore.user.application.port.in.GetUserUseCase;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/carts")
@RequiredArgsConstructor
public class CartController {

    private final GetCartUseCase getCartUseCase;
    private final AddItemToCartUseCase addItemToCartUseCase;
    private final UpdateCartItemUseCase updateCartItemUseCase;
    private final RemoveItemFromCartUseCase removeItemFromCartUseCase;
    private final ClearCartUseCase clearCartUseCase;
    private final GetUserUseCase getUserUseCase;

    @GetMapping("/my")
    public ResponseEntity<CartResponse> getMyCart(@AuthenticationPrincipal UserDetails userDetails) {
        UUID userId = resolveUserId(userDetails);
        Cart cart = getCartUseCase.getOrCreateForUser(userId);
        return ResponseEntity.ok(toResponse(cart));
    }

    @PostMapping("/my/items")
    public ResponseEntity<CartResponse> addItem(@AuthenticationPrincipal UserDetails userDetails,
                                                @Valid @RequestBody AddCartItemRequest request) {
        UUID userId = resolveUserId(userDetails);
        Cart cart = addItemToCartUseCase.addItem(userId,
                new AddItemToCartUseCase.AddItemCommand(request.productId(), request.quantity()));
        return ResponseEntity.ok(toResponse(cart));
    }

    @PutMapping("/my/items/{productId}")
    public ResponseEntity<CartResponse> updateItem(@AuthenticationPrincipal UserDetails userDetails,
                                                   @PathVariable UUID productId,
                                                   @Valid @RequestBody UpdateCartItemRequest request) {
        UUID userId = resolveUserId(userDetails);
        Cart cart = updateCartItemUseCase.updateQuantity(userId, productId, request.quantity());
        return ResponseEntity.ok(toResponse(cart));
    }

    @DeleteMapping("/my/items/{productId}")
    public ResponseEntity<CartResponse> removeItem(@AuthenticationPrincipal UserDetails userDetails,
                                                   @PathVariable UUID productId) {
        UUID userId = resolveUserId(userDetails);
        Cart cart = removeItemFromCartUseCase.removeItem(userId, productId);
        return ResponseEntity.ok(toResponse(cart));
    }

    @DeleteMapping("/my")
    public ResponseEntity<Void> clearCart(@AuthenticationPrincipal UserDetails userDetails) {
        UUID userId = resolveUserId(userDetails);
        clearCartUseCase.clear(userId);
        return ResponseEntity.noContent().build();
    }

    private UUID resolveUserId(UserDetails userDetails) {
        return getUserUseCase.getByEmail(userDetails.getUsername()).getId();
    }

    private CartResponse toResponse(Cart cart) {
        var items = cart.getItems().stream()
                .map(i -> new CartResponse.CartItemResponse(
                        i.getProductId(), i.getProductName(), i.getUnitPrice(),
                        i.getQuantity(), i.subtotal()))
                .toList();
        return new CartResponse(cart.getId(), cart.getUserId(), items, cart.total());
    }
}
