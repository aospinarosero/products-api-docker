package com.products.api.domain.port.output;

import com.products.api.domain.model.Product;

import java.util.List;
import java.util.Optional;

/**
 * Puerto de salida - Repositorio para Product
 */
public interface ProductRepositoryPort {

    Product save(Product product);

    Optional<Product> findById(Long id);

    List<Product> findAll();

    List<Product> findByCategoryId(Long categoryId);

    boolean existsById(Long id);

    void deleteById(Long id);
}
