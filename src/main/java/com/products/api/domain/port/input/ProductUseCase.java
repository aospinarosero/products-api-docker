package com.products.api.domain.port.input;

import com.products.api.domain.model.Product;

import java.util.List;

/**
 * Puerto de entrada - Casos de uso para Product (CRUD)
 */
public interface ProductUseCase {

    Product create(Product product);

    Product getById(Long id);

    List<Product> getAll();

    List<Product> getByCategory(Long categoryId);

    Product update(Long id, Product product);

    void delete(Long id);
}
