package com.pelustore.category.infrastructure.adapter.in.rest;

import com.pelustore.category.application.port.in.*;
import com.pelustore.category.domain.model.Category;
import com.pelustore.category.infrastructure.adapter.in.rest.dto.CategoryResponse;
import com.pelustore.category.infrastructure.adapter.in.rest.dto.CreateCategoryRequest;
import com.pelustore.category.infrastructure.adapter.in.rest.mapper.CategoryRestMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/categories")
@RequiredArgsConstructor
public class CategoryController {

    private final GetCategoryUseCase getCategoryUseCase;
    private final ListCategoriesUseCase listCategoriesUseCase;
    private final CreateCategoryUseCase createCategoryUseCase;
    private final DeleteCategoryUseCase deleteCategoryUseCase;
    private final CategoryRestMapper categoryRestMapper;

    @GetMapping
    public ResponseEntity<List<CategoryResponse>> listActive() {
        return ResponseEntity.ok(listCategoriesUseCase.listActive().stream()
                .map(categoryRestMapper::toResponse).toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CategoryResponse> getById(@PathVariable UUID id) {
        return ResponseEntity.ok(categoryRestMapper.toResponse(getCategoryUseCase.getById(id)));
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<CategoryResponse> create(@Valid @RequestBody CreateCategoryRequest request) {
        Category category = createCategoryUseCase.create(
                new CreateCategoryUseCase.CreateCategoryCommand(request.name(), request.description(), request.slug()));
        return ResponseEntity.status(HttpStatus.CREATED).body(categoryRestMapper.toResponse(category));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        deleteCategoryUseCase.delete(id);
        return ResponseEntity.noContent().build();
    }
}
