package com.pelustore.category.infrastructure.adapter.in.rest.mapper;

import com.pelustore.category.domain.model.Category;
import com.pelustore.category.infrastructure.adapter.in.rest.dto.CategoryResponse;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CategoryRestMapper {
    CategoryResponse toResponse(Category category);
}
