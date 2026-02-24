package com.products.api.infrastructure.adapter.input.rest.mapper;

import com.products.api.domain.model.Category;
import com.products.api.infrastructure.adapter.input.rest.dto.CategoryRequest;
import org.springframework.stereotype.Component;

@Component
public class CategoryRestMapper {

    public Category toDomain(CategoryRequest request) {
        if (request == null) {
            return null;
        }

        return Category.builder()
                .name(request.getName())
                .description(request.getDescription())
                .active(request.getActive())
                .displayOrder(request.getDisplayOrder())
                .iconUrl(request.getIconUrl())
                .build();
    }
}
