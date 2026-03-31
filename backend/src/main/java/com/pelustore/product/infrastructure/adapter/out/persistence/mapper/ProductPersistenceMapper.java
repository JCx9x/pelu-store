package com.pelustore.product.infrastructure.adapter.out.persistence.mapper;

import com.pelustore.product.domain.model.Money;
import com.pelustore.product.domain.model.Product;
import com.pelustore.product.domain.model.ProductStatus;
import com.pelustore.product.infrastructure.adapter.out.persistence.ProductJpaEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ProductPersistenceMapper {

    @Mapping(target = "price", expression = "java(Money.of(entity.getPrice(), entity.getCurrency()))")
    @Mapping(target = "status", expression = "java(ProductStatus.valueOf(entity.getStatus()))")
    Product toDomain(ProductJpaEntity entity);

    @Mapping(target = "price", expression = "java(domain.getPrice().amount())")
    @Mapping(target = "currency", expression = "java(domain.getPrice().currency())")
    @Mapping(target = "status", expression = "java(domain.getStatus().name())")
    ProductJpaEntity toEntity(Product domain);
}
