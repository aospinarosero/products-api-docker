package com.products.api.application.service;

import com.products.api.domain.exception.CategoryNotFoundException;
import com.products.api.domain.exception.ProductNotFoundException;
import com.products.api.domain.model.Product;
import com.products.api.domain.port.input.ProductUseCase;
import com.products.api.domain.port.output.CategoryRepositoryPort;
import com.products.api.domain.port.output.ProductRepositoryPort;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Servicio de aplicación que implementa los casos de uso de Product
 */
public class ProductService implements ProductUseCase {

    private final ProductRepositoryPort productRepository;
    private final CategoryRepositoryPort categoryRepository;

    public ProductService(ProductRepositoryPort productRepository,
                          CategoryRepositoryPort categoryRepository) {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
    }

    @Override
    public Product create(Product product) {
        // Validar que la categoría existe
        if (!categoryRepository.existsById(product.getCategoryId())) {
            throw new CategoryNotFoundException(product.getCategoryId());
        }

        product.setCreatedAt(LocalDateTime.now());
        product.setUpdatedAt(LocalDateTime.now());

        if (product.getAvailable() == null) {
            product.setAvailable(true);
        }
        if (product.getStock() == null) {
            product.setStock(0);
        }

        return productRepository.save(product);
    }

    @Override
    public Product getById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));
    }

    @Override
    public List<Product> getAll() {
        return productRepository.findAll();
    }

    @Override
    public List<Product> getByCategory(Long categoryId) {
        // Validar que la categoría existe
        if (!categoryRepository.existsById(categoryId)) {
            throw new CategoryNotFoundException(categoryId);
        }
        return productRepository.findByCategoryId(categoryId);
    }

    @Override
    public Product update(Long id, Product product) {
        Product existing = getById(id);

        // Validar que la nueva categoría existe
        if (!categoryRepository.existsById(product.getCategoryId())) {
            throw new CategoryNotFoundException(product.getCategoryId());
        }

        existing.setName(product.getName());
        existing.setDescription(product.getDescription());
        existing.setPrice(product.getPrice());
        existing.setStock(product.getStock());
        existing.setAvailable(product.getAvailable());
        existing.setRating(product.getRating());
        existing.setImageUrl(product.getImageUrl());
        existing.setReleaseDate(product.getReleaseDate());
        existing.setCategoryId(product.getCategoryId());
        existing.setUpdatedAt(LocalDateTime.now());

        return productRepository.save(existing);
    }

    @Override
    public void delete(Long id) {
        if (!productRepository.existsById(id)) {
            throw new ProductNotFoundException(id);
        }
        productRepository.deleteById(id);
    }
}
