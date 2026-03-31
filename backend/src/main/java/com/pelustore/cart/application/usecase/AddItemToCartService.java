package com.pelustore.cart.application.usecase;

import com.pelustore.cart.application.port.in.AddItemToCartUseCase;
import com.pelustore.cart.application.port.out.CartRepositoryPort;
import com.pelustore.cart.application.port.out.ProductQueryPort;
import com.pelustore.cart.domain.model.Cart;
import com.pelustore.cart.domain.model.CartItem;
import com.pelustore.common.domain.exception.EntityNotFoundException;
import com.pelustore.product.domain.exception.ProductNotAvailableException;

import java.util.UUID;

public class AddItemToCartService implements AddItemToCartUseCase {

    private final CartRepositoryPort cartRepositoryPort;
    private final ProductQueryPort productQueryPort;

    public AddItemToCartService(CartRepositoryPort cartRepositoryPort, ProductQueryPort productQueryPort) {
        this.cartRepositoryPort = cartRepositoryPort;
        this.productQueryPort = productQueryPort;
    }

    @Override
    public Cart addItem(UUID userId, AddItemCommand command) {
        ProductQueryPort.ProductInfo product = productQueryPort.findById(command.productId())
                .orElseThrow(() -> new EntityNotFoundException("Producto", command.productId()));

        if (!product.available()) {
            throw new ProductNotAvailableException(command.productId());
        }

        Cart cart = cartRepositoryPort.findByUserId(userId)
                .orElseGet(() -> Cart.createForUser(userId));

        CartItem item = CartItem.create(product.id(), product.name(), product.price(), command.quantity());
        cart.addItem(item);

        return cartRepositoryPort.save(cart);
    }
}
