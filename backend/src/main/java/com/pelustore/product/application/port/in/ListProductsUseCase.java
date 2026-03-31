package com.pelustore.product.application.port.in;

import com.pelustore.product.domain.model.Product;

import java.util.List;
import java.util.UUID;

public interface ListProductsUseCase {

    List<Product> listActive();

    List<Product> listAll();

    List<Product> listByCategory(UUID categoryId);
}
