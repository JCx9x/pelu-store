package com.pelustore.product.infrastructure.adapter.in.rest;

import com.pelustore.product.application.port.in.*;
import com.pelustore.product.domain.model.Product;
import com.pelustore.product.infrastructure.adapter.in.rest.dto.CreateProductRequest;
import com.pelustore.product.infrastructure.adapter.in.rest.dto.ProductResponse;
import com.pelustore.product.infrastructure.adapter.in.rest.dto.UpdateProductRequest;
import com.pelustore.product.infrastructure.adapter.in.rest.mapper.ProductRestMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
public class ProductController {

    private final GetProductUseCase getProductUseCase;
    private final ListProductsUseCase listProductsUseCase;
    private final CreateProductUseCase createProductUseCase;
    private final UpdateProductUseCase updateProductUseCase;
    private final DeleteProductUseCase deleteProductUseCase;
    private final ProductRestMapper productRestMapper;

    @GetMapping
    public ResponseEntity<List<ProductResponse>> listActive() {
        List<ProductResponse> products = listProductsUseCase.listActive().stream()
                .map(productRestMapper::toResponse)
                .toList();
        return ResponseEntity.ok(products);
    }

    @GetMapping("/admin/all")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<ProductResponse>> listAll() {
        List<ProductResponse> products = listProductsUseCase.listAll().stream()
                .map(productRestMapper::toResponse)
                .toList();
        return ResponseEntity.ok(products);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductResponse> getById(@PathVariable UUID id) {
        Product product = getProductUseCase.getById(id);
        return ResponseEntity.ok(productRestMapper.toResponse(product));
    }

    @GetMapping("/slug/{slug}")
    public ResponseEntity<ProductResponse> getBySlug(@PathVariable String slug) {
        Product product = getProductUseCase.getBySlug(slug);
        return ResponseEntity.ok(productRestMapper.toResponse(product));
    }

    @GetMapping("/category/{categoryId}")
    public ResponseEntity<List<ProductResponse>> listByCategory(@PathVariable UUID categoryId) {
        List<ProductResponse> products = listProductsUseCase.listByCategory(categoryId).stream()
                .map(productRestMapper::toResponse)
                .toList();
        return ResponseEntity.ok(products);
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ProductResponse> create(@Valid @RequestBody CreateProductRequest request) {
        CreateProductUseCase.CreateProductCommand command = new CreateProductUseCase.CreateProductCommand(
                request.name(),
                request.description(),
                request.slug(),
                request.price(),
                request.currency() != null ? request.currency() : "EUR",
                request.categoryId(),
                request.imageUrls()
        );
        Product product = createProductUseCase.create(command);
        return ResponseEntity.status(HttpStatus.CREATED).body(productRestMapper.toResponse(product));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ProductResponse> update(@PathVariable UUID id,
                                                  @Valid @RequestBody UpdateProductRequest request) {
        UpdateProductUseCase.UpdateProductCommand command = new UpdateProductUseCase.UpdateProductCommand(
                request.name(),
                request.description(),
                request.price(),
                request.currency() != null ? request.currency() : "EUR",
                request.categoryId(),
                request.imageUrls(),
                request.status()
        );
        Product product = updateProductUseCase.update(id, command);
        return ResponseEntity.ok(productRestMapper.toResponse(product));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        deleteProductUseCase.delete(id);
        return ResponseEntity.noContent().build();
    }
}
