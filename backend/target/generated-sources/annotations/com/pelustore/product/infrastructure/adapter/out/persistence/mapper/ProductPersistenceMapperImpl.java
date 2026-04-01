package com.pelustore.product.infrastructure.adapter.out.persistence.mapper;

import com.pelustore.product.domain.model.Money;
import com.pelustore.product.domain.model.Product;
import com.pelustore.product.domain.model.ProductStatus;
import com.pelustore.product.infrastructure.adapter.out.persistence.ProductJpaEntity;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-04-01T09:40:17+0200",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 17.0.16 (Ubuntu)"
)
@Component
public class ProductPersistenceMapperImpl implements ProductPersistenceMapper {

    @Override
    public Product toDomain(ProductJpaEntity entity) {
        if ( entity == null ) {
            return null;
        }

        UUID id = null;
        List<String> imageUrls = null;
        String name = null;
        String description = null;
        String slug = null;
        UUID categoryId = null;
        LocalDateTime createdAt = null;
        LocalDateTime updatedAt = null;

        id = entity.getId();
        List<String> list = entity.getImageUrls();
        if ( list != null ) {
            imageUrls = new ArrayList<String>( list );
        }
        name = entity.getName();
        description = entity.getDescription();
        slug = entity.getSlug();
        categoryId = entity.getCategoryId();
        createdAt = entity.getCreatedAt();
        updatedAt = entity.getUpdatedAt();

        Money price = Money.of(entity.getPrice(), entity.getCurrency());
        ProductStatus status = ProductStatus.valueOf(entity.getStatus());

        Product product = new Product( id, name, description, slug, price, status, categoryId, imageUrls, createdAt, updatedAt );

        return product;
    }

    @Override
    public ProductJpaEntity toEntity(Product domain) {
        if ( domain == null ) {
            return null;
        }

        ProductJpaEntity productJpaEntity = new ProductJpaEntity();

        productJpaEntity.setId( domain.getId() );
        productJpaEntity.setName( domain.getName() );
        productJpaEntity.setDescription( domain.getDescription() );
        productJpaEntity.setSlug( domain.getSlug() );
        productJpaEntity.setCategoryId( domain.getCategoryId() );
        List<String> list = domain.getImageUrls();
        if ( list != null ) {
            productJpaEntity.setImageUrls( new ArrayList<String>( list ) );
        }
        productJpaEntity.setCreatedAt( domain.getCreatedAt() );
        productJpaEntity.setUpdatedAt( domain.getUpdatedAt() );

        productJpaEntity.setPrice( domain.getPrice().amount() );
        productJpaEntity.setCurrency( domain.getPrice().currency() );
        productJpaEntity.setStatus( domain.getStatus().name() );

        return productJpaEntity;
    }
}
