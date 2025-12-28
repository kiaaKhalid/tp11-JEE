package com.example.demo.service;

import com.example.demo.entity.CategoryEntity;
import com.example.demo.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Service for managing categories.
 */
@Service
@RequiredArgsConstructor
public class CategoryService {

    private final CategoryRepository categoryRepository;

    /**
     * Create a new category.
     * @param category the category to create
     * @return the created category
     */
    public CategoryEntity create(CategoryEntity category) {
        return categoryRepository.save(category);
    }

    /**
     * Update an existing category.
     * @param id the category ID
     * @param category the updated category data
     * @return the updated category
     */
    public CategoryEntity update(Long id, CategoryEntity category) {
        CategoryEntity existing = categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found with id: " + id));
        existing.setName(category.getName());
        existing.setDescription(category.getDescription());
        return categoryRepository.save(existing);
    }

    /**
     * Delete a category by ID.
     * @param id the category ID
     */
    public void delete(Long id) {
        categoryRepository.deleteById(id);
    }

    /**
     * Get a category by ID.
     * @param id the category ID
     * @return the category
     */
    public CategoryEntity get(Long id) {
        return categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found with id: " + id));
    }

    /**
     * List all categories.
     * @return list of all categories
     */
    public List<CategoryEntity> list() {
        return categoryRepository.findAll();
    }
}
