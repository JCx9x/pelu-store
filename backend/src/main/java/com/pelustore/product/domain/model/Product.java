package com.pelustore.product.domain.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Product {

    private UUID id;
    private String name;
    private String description;
    private String slug;
    private Money price;
    private ProductStatus status;
    private UUID categoryId;
    private List<String> imageUrls;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public Product(UUID id, String name, String description, String slug, Money price,
                   ProductStatus status, UUID categoryId, List<String> imageUrls,
                   LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.slug = slug;
        this.price = price;
        this.status = status;
        this.categoryId = categoryId;
        this.imageUrls = imageUrls != null ? imageUrls : new ArrayList<>();
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public static Product create(String name, String description, String slug, Money price,
                                  UUID categoryId, List<String> imageUrls) {
        return new Product(null, name, description, slug, price, ProductStatus.ACTIVE,
                categoryId, imageUrls, LocalDateTime.now(), LocalDateTime.now());
    }

    public void activate() {
        this.status = ProductStatus.ACTIVE;
        this.updatedAt = LocalDateTime.now();
    }

    public void deactivate() {
        this.status = ProductStatus.INACTIVE;
        this.updatedAt = LocalDateTime.now();
    }

    public boolean isAvailable() {
        return status == ProductStatus.ACTIVE;
    }

    public void update(String name, String description, Money price, UUID categoryId,
                       List<String> imageUrls, ProductStatus status) {
        this.name = name;
        this.description = description;
        this.price = price;
        this.categoryId = categoryId;
        this.imageUrls = imageUrls != null ? imageUrls : new ArrayList<>();
        this.status = status;
        this.updatedAt = LocalDateTime.now();
    }

    // Getters
    public UUID getId() { return id; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public String getSlug() { return slug; }
    public Money getPrice() { return price; }
    public ProductStatus getStatus() { return status; }
    public UUID getCategoryId() { return categoryId; }
    public List<String> getImageUrls() { return imageUrls; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }

    public void setId(UUID id) { this.id = id; }
}
