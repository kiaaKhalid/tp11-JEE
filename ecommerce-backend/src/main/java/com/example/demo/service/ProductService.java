package com.example.demo.service;

import com.example.demo.entity.ProductEntity;
import com.example.demo.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Service for managing products.
 */
@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    /**
     * Create a new product.
     * @param product the product to create
     * @return the created product
     */
    public ProductEntity create(ProductEntity product) {
        return productRepository.save(product);
    }

    /**
     * Update an existing product.
     * @param id the product ID
     * @param product the updated product data
     * @return the updated product
     */
    public ProductEntity update(Long id, ProductEntity product) {
        ProductEntity existing = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));
        existing.setName(product.getName());
        existing.setPrice(product.getPrice());
        existing.setStock(product.getStock());
        existing.setCategory(product.getCategory());
        return productRepository.save(existing);
    }

    /**
     * Delete a product by ID.
     * @param id the product ID
     */
    public void delete(Long id) {
        productRepository.deleteById(id);
    }

    /**
     * Get a product by ID.
     * @param id the product ID
     * @return the product
     */
    public ProductEntity get(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));
    }

    /**
     * List all products.
     * @return list of all products
     */
    public List<ProductEntity> list() {
        return productRepository.findAll();
    }

    /**
     * List all products by category ID.
     * @param categoryId the category ID
     * @return list of products in the category
     */
    public List<ProductEntity> listByCategory(Long categoryId) {
        return productRepository.findByCategoryId(categoryId);
    }
}
