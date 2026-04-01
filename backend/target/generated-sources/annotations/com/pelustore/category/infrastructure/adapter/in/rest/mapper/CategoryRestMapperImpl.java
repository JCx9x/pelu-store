package com.pelustore.category.infrastructure.adapter.in.rest.mapper;

import com.pelustore.category.domain.model.Category;
import com.pelustore.category.infrastructure.adapter.in.rest.dto.CategoryResponse;
import java.util.UUID;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-04-01T13:42:42+0200",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 17.0.16 (Ubuntu)"
)
@Component
public class CategoryRestMapperImpl implements CategoryRestMapper {

    @Override
    public CategoryResponse toResponse(Category category) {
        if ( category == null ) {
            return null;
        }

        UUID id = null;
        String name = null;
        String description = null;
        String slug = null;
        boolean active = false;

        id = category.getId();
        name = category.getName();
        description = category.getDescription();
        slug = category.getSlug();
        active = category.isActive();

        CategoryResponse categoryResponse = new CategoryResponse( id, name, description, slug, active );

        return categoryResponse;
    }
}
