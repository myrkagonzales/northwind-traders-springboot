package com.pluralsight.northwindtradersspringboot.service;

import com.pluralsight.northwindtradersspringboot.model.Category;
import com.pluralsight.northwindtradersspringboot.model.Product;
import com.pluralsight.northwindtradersspringboot.repository.CategoryRepository;
import com.pluralsight.northwindtradersspringboot.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;


@Service
public class ProductService {

    //creating the property for the repository
    private ProductRepository productRepository;
    private CategoryRepository categoryRepository;

    // constructor repository will pass in to
    public ProductService(ProductRepository productRepository,
                          CategoryRepository categoryRepository) {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
    }


    public List<Product> getAllProducts() {
        //use the repository ot get all products from the database
        return productRepository.findAll();
    }

    public Optional<Product> getProductById(Long id) {
        return productRepository.findById(id);
    }

    public Product createProduct(Product product) {
        Long categoryId = product.getCategory().getCategoryId();

        Category category = categoryRepository.findById(categoryId).orElseThrow(
                () -> new RuntimeException(
                "Category not found"));
        product.setCategory(category);
        return productRepository.save(product);
    }
    public Product updateProduct(Long id, Product product) {
        Product existingProduct = productRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Product not found"));

        // update existing product from data from updated data passed
        existingProduct.setName(product.getName());
        Long categoryId = product.getCategory().getCategoryId();
        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new RuntimeException("Category not found"));
        existingProduct.setCategory(category);
        existingProduct.setPrice(product.getPrice());

        // save the existing product with the updates
        return productRepository.save(existingProduct);
    }
    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }

    // find products that match the name entered
    public List<Product> getProductsByName(String name) {
        return productRepository.findByName(name);
    }
    // find products that belong by the category
    public List<Product> getProductsByCategory(Long category) {
        return productRepository.findByCategory_CategoryId(category);
    }
    // find products that have the specified price
    public List<Product> getProductsByPrice(BigDecimal price) {
        return productRepository.findByPrice(price);
    }
}
