package com.products.api.domain.port.input;

import com.products.api.domain.model.Category;

import java.util.List;

/**
 * Puerto de entrada - Casos de uso para Category (CRUD)
 */
public interface CategoryUseCase {

    Category create(Category category);

    Category getById(Long id);

    List<Category> getAll();

    Category update(Long id, Category category);

    void delete(Long id);
}
