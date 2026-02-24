package com.products.api.domain.model;

import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Entidad de dominio Category
 * 7 campos con diferentes tipos de datos
 */
public class Category {

    private Long id;                    // BIGINT
    private String name;                // VARCHAR(100)
    private String description;         // TEXT
    private Boolean active;             // BOOLEAN
    private Integer displayOrder;       // INT
    private String iconUrl;             // VARCHAR(255)
    private LocalDateTime createdAt;    // DATETIME

    public Category() {
    }

    public Category(Long id, String name, String description, Boolean active,
                    Integer displayOrder, String iconUrl, LocalDateTime createdAt) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.active = active;
        this.displayOrder = displayOrder;
        this.iconUrl = iconUrl;
        this.createdAt = createdAt;
    }

    // Builder pattern para crear instancias
    public static CategoryBuilder builder() {
        return new CategoryBuilder();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Boolean getActive() {
        return active;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }

    public Integer getDisplayOrder() {
        return displayOrder;
    }

    public void setDisplayOrder(Integer displayOrder) {
        this.displayOrder = displayOrder;
    }

    public String getIconUrl() {
        return iconUrl;
    }

    public void setIconUrl(String iconUrl) {
        this.iconUrl = iconUrl;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Category category = (Category) o;
        return Objects.equals(id, category.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    // Builder class
    public static class CategoryBuilder {
        private Long id;
        private String name;
        private String description;
        private Boolean active = true;
        private Integer displayOrder;
        private String iconUrl;
        private LocalDateTime createdAt;

        public CategoryBuilder id(Long id) {
            this.id = id;
            return this;
        }

        public CategoryBuilder name(String name) {
            this.name = name;
            return this;
        }

        public CategoryBuilder description(String description) {
            this.description = description;
            return this;
        }

        public CategoryBuilder active(Boolean active) {
            this.active = active;
            return this;
        }

        public CategoryBuilder displayOrder(Integer displayOrder) {
            this.displayOrder = displayOrder;
            return this;
        }

        public CategoryBuilder iconUrl(String iconUrl) {
            this.iconUrl = iconUrl;
            return this;
        }

        public CategoryBuilder createdAt(LocalDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        public Category build() {
            return new Category(id, name, description, active, displayOrder, iconUrl, createdAt);
        }
    }
}
