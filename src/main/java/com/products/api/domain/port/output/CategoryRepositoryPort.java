package com.products.api.domain.port.output;

import com.products.api.domain.model.Category;

import java.util.List;
import java.util.Optional;

/**
 * Puerto de salida - Repositorio para Category
 */
public interface CategoryRepositoryPort {

    Category save(Category category);

    Optional<Category> findById(Long id);

    List<Category> findAll();

    boolean existsById(Long id);

    void deleteById(Long id);
}
