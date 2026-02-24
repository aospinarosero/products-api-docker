package com.products.api.infrastructure.adapter.output.persistence.mapper;

import com.products.api.domain.model.Category;
import com.products.api.infrastructure.adapter.output.persistence.entity.CategoryJpaEntity;
import org.springframework.stereotype.Component;

@Component
public class CategoryPersistenceMapper {

    public CategoryJpaEntity toJpaEntity(Category category) {
        if (category == null) {
            return null;
        }

        CategoryJpaEntity entity = new CategoryJpaEntity();
        entity.setId(category.getId());
        entity.setName(category.getName());
        entity.setDescription(category.getDescription());
        entity.setActive(category.getActive());
        entity.setDisplayOrder(category.getDisplayOrder());
        entity.setIconUrl(category.getIconUrl());
        entity.setCreatedAt(category.getCreatedAt());

        return entity;
    }

    public Category toDomain(CategoryJpaEntity entity) {
        if (entity == null) {
            return null;
        }

        return Category.builder()
                .id(entity.getId())
                .name(entity.getName())
                .description(entity.getDescription())
                .active(entity.getActive())
                .displayOrder(entity.getDisplayOrder())
                .iconUrl(entity.getIconUrl())
                .createdAt(entity.getCreatedAt())
                .build();
    }
}
