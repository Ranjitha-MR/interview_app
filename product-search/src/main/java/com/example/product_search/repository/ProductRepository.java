package com.example.product_search.repository;

import com.example.product_search.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ProductRepository
        extends JpaRepository<Product, Long> {

    @Query("""
        SELECT p FROM Product p
        WHERE p.active = true
        AND (:name IS NULL OR
             LOWER(p.name) LIKE LOWER(CONCAT(:name, '%')))
        AND (:category IS NULL OR p.category = :category)
        ORDER BY p.name ASC, p.id ASC
        """)
    Page<Product> searchProducts(
            @Param("name") String name,
            @Param("category") String category,
            Pageable pageable
    );
}
