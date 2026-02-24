package com.products.api.infrastructure.adapter.output.persistence.mapper;

import com.products.api.domain.model.Product;
import com.products.api.infrastructure.adapter.output.persistence.entity.ProductJpaEntity;
import org.springframework.stereotype.Component;

@Component
public class ProductPersistenceMapper {

    public ProductJpaEntity toJpaEntity(Product product) {
        if (product == null) {
            return null;
        }

        ProductJpaEntity entity = new ProductJpaEntity();
        entity.setId(product.getId());
        entity.setName(product.getName());
        entity.setDescription(product.getDescription());
        entity.setPrice(product.getPrice());
        entity.setStock(product.getStock());
        entity.setAvailable(product.getAvailable());
        entity.setRating(product.getRating());
        entity.setImageUrl(product.getImageUrl());
        entity.setReleaseDate(product.getReleaseDate());
        entity.setCreatedAt(product.getCreatedAt());
        entity.setUpdatedAt(product.getUpdatedAt());
        entity.setCategoryId(product.getCategoryId());

        return entity;
    }

    public Product toDomain(ProductJpaEntity entity) {
        if (entity == null) {
            return null;
        }

        return Product.builder()
                .id(entity.getId())
                .name(entity.getName())
                .description(entity.getDescription())
                .price(entity.getPrice())
                .stock(entity.getStock())
                .available(entity.getAvailable())
                .rating(entity.getRating())
                .imageUrl(entity.getImageUrl())
                .releaseDate(entity.getReleaseDate())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .categoryId(entity.getCategoryId())
                .build();
    }
}
