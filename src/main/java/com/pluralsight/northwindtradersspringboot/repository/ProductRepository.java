package com.pluralsight.northwindtradersspringboot.repository;

import com.pluralsight.northwindtradersspringboot.model.Product;
import com.pluralsight.northwindtradersspringboot.model.Supplier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    // find products using name,ID, or price
    List<Product> findByName (String name);
    List<Product> findByCategory_CategoryId (Long categoryId);
    List<Product> findBySupplier_SupplierId(Long supplierId);
    List<Product> findByPrice (BigDecimal price);

    Long supplier(Supplier supplier);
}
