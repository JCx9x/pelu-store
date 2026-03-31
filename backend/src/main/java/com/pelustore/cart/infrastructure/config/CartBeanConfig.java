package com.pelustore.cart.infrastructure.config;

import com.pelustore.cart.application.port.out.CartRepositoryPort;
import com.pelustore.cart.application.port.out.ProductQueryPort;
import com.pelustore.cart.application.usecase.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CartBeanConfig {

    @Bean
    public GetCartService getCartService(CartRepositoryPort cartRepositoryPort) {
        return new GetCartService(cartRepositoryPort);
    }

    @Bean
    public AddItemToCartService addItemToCartService(CartRepositoryPort cartRepositoryPort,
                                                     ProductQueryPort productQueryPort) {
        return new AddItemToCartService(cartRepositoryPort, productQueryPort);
    }

    @Bean
    public UpdateCartItemService updateCartItemService(CartRepositoryPort cartRepositoryPort) {
        return new UpdateCartItemService(cartRepositoryPort);
    }

    @Bean
    public RemoveItemFromCartService removeItemFromCartService(CartRepositoryPort cartRepositoryPort) {
        return new RemoveItemFromCartService(cartRepositoryPort);
    }

    @Bean
    public ClearCartService clearCartService(CartRepositoryPort cartRepositoryPort) {
        return new ClearCartService(cartRepositoryPort);
    }
}
