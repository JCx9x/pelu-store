package com.pelustore.category.infrastructure.adapter.out.persistence.mapper;

import com.pelustore.category.domain.model.Category;
import com.pelustore.category.infrastructure.adapter.out.persistence.CategoryJpaEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CategoryPersistenceMapper {

    Category toDomain(CategoryJpaEntity entity);

    CategoryJpaEntity toEntity(Category domain);
}
