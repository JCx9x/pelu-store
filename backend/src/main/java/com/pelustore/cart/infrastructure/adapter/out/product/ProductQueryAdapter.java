package com.pelustore.cart.infrastructure.adapter.out.product;

import com.pelustore.cart.application.port.out.ProductQueryPort;
import com.pelustore.product.infrastructure.adapter.out.persistence.ProductJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class ProductQueryAdapter implements ProductQueryPort {

    private final ProductJpaRepository productJpaRepository;

    @Override
    public Optional<ProductInfo> findById(UUID id) {
        return productJpaRepository.findById(id)
                .map(p -> new ProductInfo(p.getId(), p.getName(), p.getPrice(), "ACTIVE".equals(p.getStatus())));
    }
}
