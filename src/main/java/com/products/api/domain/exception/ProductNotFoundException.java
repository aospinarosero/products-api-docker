package com.products.api.domain.exception;

public class ProductNotFoundException extends DomainException {

    public ProductNotFoundException(Long id) {
        super("Producto no encontrado con ID: " + id);
    }

    public ProductNotFoundException(String message) {
        super(message);
    }
}
