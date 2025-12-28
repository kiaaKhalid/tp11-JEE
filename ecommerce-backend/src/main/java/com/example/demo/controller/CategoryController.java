package com.example.demo.controller;

import com.example.demo.entity.CategoryEntity;
import com.example.demo.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller for managing categories.
 */
@RestController
@RequestMapping("/api/categories")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
public class CategoryController {

    private final CategoryService categoryService;

    /**
     * Get all categories.
     */
    @GetMapping
    public ResponseEntity<List<CategoryEntity>> list() {
        return ResponseEntity.ok(categoryService.list());
    }

    /**
     * Get a category by ID.
     */
    @GetMapping("/{id}")
    public ResponseEntity<CategoryEntity> get(@PathVariable Long id) {
        return ResponseEntity.ok(categoryService.get(id));
    }

    /**
     * Create a new category.
     */
    @PostMapping
    public ResponseEntity<CategoryEntity> create(@RequestBody CategoryEntity category) {
        return new ResponseEntity<>(categoryService.create(category), HttpStatus.CREATED);
    }

    /**
     * Update an existing category.
     */
    @PutMapping("/{id}")
    public ResponseEntity<CategoryEntity> update(@PathVariable Long id, @RequestBody CategoryEntity category) {
        return ResponseEntity.ok(categoryService.update(id, category));
    }

    /**
     * Delete a category.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        categoryService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
