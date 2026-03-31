package com.pelustore.cart.infrastructure.adapter.out.persistence;

import com.pelustore.cart.application.port.out.CartRepositoryPort;
import com.pelustore.cart.domain.model.Cart;
import com.pelustore.cart.domain.model.CartItem;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class CartPersistenceAdapter implements CartRepositoryPort {

    private final CartJpaRepository cartJpaRepository;

    @Override
    @Transactional
    public Cart save(Cart cart) {
        CartJpaEntity entity = cartJpaRepository.findByUserId(cart.getUserId())
                .orElseGet(CartJpaEntity::new);

        entity.setUserId(cart.getUserId());
        entity.getItems().clear();

        for (CartItem item : cart.getItems()) {
            CartItemJpaEntity itemEntity = new CartItemJpaEntity();
            itemEntity.setId(item.getId());
            itemEntity.setProductId(item.getProductId());
            itemEntity.setProductName(item.getProductName());
            itemEntity.setUnitPrice(item.getUnitPrice());
            itemEntity.setQuantity(item.getQuantity());
            itemEntity.setCart(entity);
            entity.getItems().add(itemEntity);
        }

        CartJpaEntity saved = cartJpaRepository.save(entity);
        return toDomain(saved);
    }

    @Override
    public Optional<Cart> findByUserId(UUID userId) {
        return cartJpaRepository.findByUserId(userId).map(this::toDomain);
    }

    @Override
    @Transactional
    public void deleteByUserId(UUID userId) {
        cartJpaRepository.deleteByUserId(userId);
    }

    private Cart toDomain(CartJpaEntity entity) {
        List<CartItem> items = entity.getItems().stream()
                .map(i -> new CartItem(i.getId(), i.getProductId(), i.getProductName(),
                        i.getUnitPrice(), i.getQuantity()))
                .toList();
        return new Cart(entity.getId(), entity.getUserId(), new ArrayList<>(items),
                entity.getCreatedAt(), entity.getUpdatedAt());
    }
}
