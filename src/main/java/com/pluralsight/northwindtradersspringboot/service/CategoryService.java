package com.pluralsight.northwindtradersspringboot.service;


import com.pluralsight.northwindtradersspringboot.model.Category;
import com.pluralsight.northwindtradersspringboot.repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Service
public class CategoryService {

    private CategoryRepository categoryRepository;

    // Pass the repository into the service
    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    // get all categories from the database
    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    // find a category using ID
    public Optional<Category> getCategoryById(Long id) {
        return categoryRepository.findById(id);
    }

    // add a new category to the database
    public Category createCategory(Category category) {
        return categoryRepository.save(category);
    }

    // update an existing category using id
    public Category updateCategory(Long id, Category category) {
        Category existingCategory = categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found"));

        existingCategory.setName(category.getName());
        existingCategory.setDescription(category.getDescription());

        return categoryRepository.save(existingCategory);
    }
    // delete a category using its ID
    public void deleteCategory(Long id) {
        categoryRepository.deleteById(id);
    }
}
