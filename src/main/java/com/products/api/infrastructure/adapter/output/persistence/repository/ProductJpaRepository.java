package com.products.api.infrastructure.adapter.output.persistence.repository;

import com.products.api.infrastructure.adapter.output.persistence.entity.ProductJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductJpaRepository extends JpaRepository<ProductJpaEntity, Long> {

    List<ProductJpaEntity> findByCategoryId(Long categoryId);
}
