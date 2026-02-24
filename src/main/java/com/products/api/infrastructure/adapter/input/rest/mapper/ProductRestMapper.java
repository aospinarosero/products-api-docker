package com.products.api.infrastructure.adapter.input.rest.mapper;

import com.products.api.domain.model.Product;
import com.products.api.infrastructure.adapter.input.rest.dto.ProductRequest;
import org.springframework.stereotype.Component;

@Component
public class ProductRestMapper {

    public Product toDomain(ProductRequest request) {
        if (request == null) {
            return null;
        }

        return Product.builder()
                .name(request.getName())
                .description(request.getDescription())
                .price(request.getPrice())
                .stock(request.getStock())
                .available(request.getAvailable())
                .rating(request.getRating())
                .imageUrl(request.getImageUrl())
                .releaseDate(request.getReleaseDate())
                .categoryId(request.getCategoryId())
                .build();
    }
}
