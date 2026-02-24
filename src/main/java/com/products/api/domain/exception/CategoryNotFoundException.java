package com.products.api.domain.exception;

public class CategoryNotFoundException extends DomainException {

    public CategoryNotFoundException(Long id) {
        super("Categoría no encontrada con ID: " + id);
    }

    public CategoryNotFoundException(String message) {
        super(message);
    }
}
