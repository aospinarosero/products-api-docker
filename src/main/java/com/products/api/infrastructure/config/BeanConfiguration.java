package com.products.api.infrastructure.config;

import com.products.api.application.service.CategoryService;
import com.products.api.application.service.ProductService;
import com.products.api.domain.port.input.CategoryUseCase;
import com.products.api.domain.port.input.ProductUseCase;
import com.products.api.domain.port.output.CategoryRepositoryPort;
import com.products.api.domain.port.output.ProductRepositoryPort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Configuración de beans para inyección de dependencias
 * Conecta los puertos con sus implementaciones
 */
@Configuration
public class BeanConfiguration {

    @Bean
    public CategoryUseCase categoryUseCase(CategoryRepositoryPort categoryRepositoryPort) {
        return new CategoryService(categoryRepositoryPort);
    }

    @Bean
    public ProductUseCase productUseCase(ProductRepositoryPort productRepositoryPort,
                                          CategoryRepositoryPort categoryRepositoryPort) {
        return new ProductService(productRepositoryPort, categoryRepositoryPort);
    }
}
