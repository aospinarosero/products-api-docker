package com.products.api.infrastructure.adapter.input.rest;

import com.products.api.domain.model.Category;
import com.products.api.domain.port.input.CategoryUseCase;
import com.products.api.infrastructure.adapter.input.rest.dto.ApiResponse;
import com.products.api.infrastructure.adapter.input.rest.dto.CategoryRequest;
import com.products.api.infrastructure.adapter.input.rest.mapper.CategoryRestMapper;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
@CrossOrigin(origins = "*")
public class CategoryController {

    private final CategoryUseCase categoryUseCase;
    private final CategoryRestMapper mapper;

    public CategoryController(CategoryUseCase categoryUseCase, CategoryRestMapper mapper) {
        this.categoryUseCase = categoryUseCase;
        this.mapper = mapper;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Category>> create(@Valid @RequestBody CategoryRequest request) {
        Category category = mapper.toDomain(request);
        Category created = categoryUseCase.create(category);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success("Categoría creada exitosamente", created));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Category>>> getAll() {
        List<Category> categories = categoryUseCase.getAll();
        return ResponseEntity.ok(ApiResponse.success(categories));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Category>> getById(@PathVariable Long id) {
        Category category = categoryUseCase.getById(id);
        return ResponseEntity.ok(ApiResponse.success(category));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Category>> update(@PathVariable Long id,
                                                         @Valid @RequestBody CategoryRequest request) {
        Category category = mapper.toDomain(request);
        Category updated = categoryUseCase.update(id, category);
        return ResponseEntity.ok(ApiResponse.success("Categoría actualizada exitosamente", updated));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        categoryUseCase.delete(id);
        return ResponseEntity.ok(ApiResponse.success("Categoría eliminada exitosamente", null));
    }
}
