package com.pelustore.category.infrastructure.adapter.out.persistence.mapper;

import com.pelustore.category.domain.model.Category;
import com.pelustore.category.infrastructure.adapter.out.persistence.CategoryJpaEntity;
import java.time.LocalDateTime;
import java.util.UUID;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-04-01T13:42:42+0200",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 17.0.16 (Ubuntu)"
)
@Component
public class CategoryPersistenceMapperImpl implements CategoryPersistenceMapper {

    @Override
    public Category toDomain(CategoryJpaEntity entity) {
        if ( entity == null ) {
            return null;
        }

        UUID id = null;
        String name = null;
        String description = null;
        String slug = null;
        boolean active = false;
        LocalDateTime createdAt = null;
        LocalDateTime updatedAt = null;

        id = entity.getId();
        name = entity.getName();
        description = entity.getDescription();
        slug = entity.getSlug();
        active = entity.isActive();
        createdAt = entity.getCreatedAt();
        updatedAt = entity.getUpdatedAt();

        Category category = new Category( id, name, description, slug, active, createdAt, updatedAt );

        return category;
    }

    @Override
    public CategoryJpaEntity toEntity(Category domain) {
        if ( domain == null ) {
            return null;
        }

        CategoryJpaEntity categoryJpaEntity = new CategoryJpaEntity();

        categoryJpaEntity.setId( domain.getId() );
        categoryJpaEntity.setName( domain.getName() );
        categoryJpaEntity.setDescription( domain.getDescription() );
        categoryJpaEntity.setSlug( domain.getSlug() );
        categoryJpaEntity.setActive( domain.isActive() );
        categoryJpaEntity.setCreatedAt( domain.getCreatedAt() );
        categoryJpaEntity.setUpdatedAt( domain.getUpdatedAt() );

        return categoryJpaEntity;
    }
}
