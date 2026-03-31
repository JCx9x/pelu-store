package com.pelustore.product.infrastructure.adapter.in.rest.mapper;

import com.pelustore.product.domain.model.Product;
import com.pelustore.product.infrastructure.adapter.in.rest.dto.ProductResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ProductRestMapper {

    @Mapping(target = "price", expression = "java(product.getPrice().amount())")
    @Mapping(target = "currency", expression = "java(product.getPrice().currency())")
    @Mapping(target = "status", expression = "java(product.getStatus().name())")
    ProductResponse toResponse(Product product);
}
