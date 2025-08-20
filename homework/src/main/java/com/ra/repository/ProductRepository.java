package com.ra.repository;

import com.ra.model.Category;
import com.ra.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findByProductNameIgnoreCase(String productName);

    List<Product> findByCategoryId(Long categoryId);

    List<Product> findByProductNameContainingIgnoreCaseAndCategoryId(String productName, Long categoryId);
}
