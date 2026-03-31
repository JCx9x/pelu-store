package com.pelustore.cart.application.port.out;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.UUID;

public interface ProductQueryPort {

    Optional<ProductInfo> findById(UUID id);

    record ProductInfo(UUID id, String name, BigDecimal price, boolean available) {}
}
