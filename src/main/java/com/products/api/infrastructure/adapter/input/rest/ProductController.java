package com.products.api.infrastructure.adapter.input.rest;

import com.products.api.domain.model.Product;
import com.products.api.domain.port.input.ProductUseCase;
import com.products.api.infrastructure.adapter.input.rest.dto.ApiResponse;
import com.products.api.infrastructure.adapter.input.rest.dto.ProductRequest;
import com.products.api.infrastructure.adapter.input.rest.mapper.ProductRestMapper;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins = "*")
public class ProductController {

    private final ProductUseCase productUseCase;
    private final ProductRestMapper mapper;

    public ProductController(ProductUseCase productUseCase, ProductRestMapper mapper) {
        this.productUseCase = productUseCase;
        this.mapper = mapper;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Product>> create(@Valid @RequestBody ProductRequest request) {
        Product product = mapper.toDomain(request);
        Product created = productUseCase.create(product);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success("Producto creado exitosamente", created));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Product>>> getAll() {
        List<Product> products = productUseCase.getAll();
        return ResponseEntity.ok(ApiResponse.success(products));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Product>> getById(@PathVariable Long id) {
        Product product = productUseCase.getById(id);
        return ResponseEntity.ok(ApiResponse.success(product));
    }

    @GetMapping("/category/{categoryId}")
    public ResponseEntity<ApiResponse<List<Product>>> getByCategory(@PathVariable Long categoryId) {
        List<Product> products = productUseCase.getByCategory(categoryId);
        return ResponseEntity.ok(ApiResponse.success(products));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Product>> update(@PathVariable Long id,
                                                        @Valid @RequestBody ProductRequest request) {
        Product product = mapper.toDomain(request);
        Product updated = productUseCase.update(id, product);
        return ResponseEntity.ok(ApiResponse.success("Producto actualizado exitosamente", updated));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        productUseCase.delete(id);
        return ResponseEntity.ok(ApiResponse.success("Producto eliminado exitosamente", null));
    }
}
