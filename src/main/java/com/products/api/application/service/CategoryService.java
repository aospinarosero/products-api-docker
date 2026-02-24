package com.products.api.application.service;

import com.products.api.domain.exception.CategoryNotFoundException;
import com.products.api.domain.model.Category;
import com.products.api.domain.port.input.CategoryUseCase;
import com.products.api.domain.port.output.CategoryRepositoryPort;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Servicio de aplicación que implementa los casos de uso de Category
 */
public class CategoryService implements CategoryUseCase {

    private final CategoryRepositoryPort categoryRepository;

    public CategoryService(CategoryRepositoryPort categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    @Override
    public Category create(Category category) {
        category.setCreatedAt(LocalDateTime.now());
        if (category.getActive() == null) {
            category.setActive(true);
        }
        return categoryRepository.save(category);
    }

    @Override
    public Category getById(Long id) {
        return categoryRepository.findById(id)
                .orElseThrow(() -> new CategoryNotFoundException(id));
    }

    @Override
    public List<Category> getAll() {
        return categoryRepository.findAll();
    }

    @Override
    public Category update(Long id, Category category) {
        Category existing = getById(id);

        existing.setName(category.getName());
        existing.setDescription(category.getDescription());
        existing.setActive(category.getActive());
        existing.setDisplayOrder(category.getDisplayOrder());
        existing.setIconUrl(category.getIconUrl());

        return categoryRepository.save(existing);
    }

    @Override
    public void delete(Long id) {
        if (!categoryRepository.existsById(id)) {
            throw new CategoryNotFoundException(id);
        }
        categoryRepository.deleteById(id);
    }
}
