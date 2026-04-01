package com.pelustore.product.infrastructure.adapter.in.rest.mapper;

import com.pelustore.product.domain.model.Product;
import com.pelustore.product.infrastructure.adapter.in.rest.dto.ProductResponse;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-04-01T13:42:42+0200",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 17.0.16 (Ubuntu)"
)
@Component
public class ProductRestMapperImpl implements ProductRestMapper {

    @Override
    public ProductResponse toResponse(Product product) {
        if ( product == null ) {
            return null;
        }

        UUID id = null;
        String name = null;
        String description = null;
        String slug = null;
        UUID categoryId = null;
        List<String> imageUrls = null;
        LocalDateTime createdAt = null;

        id = product.getId();
        name = product.getName();
        description = product.getDescription();
        slug = product.getSlug();
        categoryId = product.getCategoryId();
        List<String> list = product.getImageUrls();
        if ( list != null ) {
            imageUrls = new ArrayList<String>( list );
        }
        createdAt = product.getCreatedAt();

        BigDecimal price = product.getPrice().amount();
        String currency = product.getPrice().currency();
        String status = product.getStatus().name();

        ProductResponse productResponse = new ProductResponse( id, name, description, slug, price, currency, status, categoryId, imageUrls, createdAt );

        return productResponse;
    }
}
