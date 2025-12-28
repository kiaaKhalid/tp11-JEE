package com.example.demo.controller;

import com.example.demo.entity.ProductEntity;
import com.example.demo.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller for managing products.
 */
@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
public class ProductController {

    private final ProductService productService;

    /**
     * Get all products.
     */
    @GetMapping
    public ResponseEntity<List<ProductEntity>> list() {
        return ResponseEntity.ok(productService.list());
    }

    /**
     * Get a product by ID.
     */
    @GetMapping("/{id}")
    public ResponseEntity<ProductEntity> get(@PathVariable Long id) {
        return ResponseEntity.ok(productService.get(id));
    }

    /**
     * Get all products by category ID.
     */
    @GetMapping("/category/{categoryId}")
    public ResponseEntity<List<ProductEntity>> listByCategory(@PathVariable Long categoryId) {
        return ResponseEntity.ok(productService.listByCategory(categoryId));
    }

    /**
     * Create a new product.
     */
    @PostMapping
    public ResponseEntity<ProductEntity> create(@RequestBody ProductEntity product) {
        return new ResponseEntity<>(productService.create(product), HttpStatus.CREATED);
    }

    /**
     * Update an existing product.
     */
    @PutMapping("/{id}")
    public ResponseEntity<ProductEntity> update(@PathVariable Long id, @RequestBody ProductEntity product) {
        return ResponseEntity.ok(productService.update(id, product));
    }

    /**
     * Delete a product.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        productService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
