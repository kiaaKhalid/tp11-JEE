package com.example.demo.repository;

import com.example.demo.entity.ProductEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository for ProductEntity.
 */
@Repository
public interface ProductRepository extends JpaRepository<ProductEntity, Long> {
    
    /**
     * Find all products by category ID.
     * @param categoryId the category ID
     * @return list of products in the category
     */
    List<ProductEntity> findByCategoryId(Long categoryId);
}
