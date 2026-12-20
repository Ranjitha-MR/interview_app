
package com.example.product_search.repository;

import com.example.product_search.entity.Product;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;

import static org.junit.jupiter.api.Assertions.*;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.test.annotation.Rollback;

@DataJpaTest
@ActiveProfiles("test")
@Transactional
@Rollback
class ProductRepositoryTest {

    @Autowired
    private ProductRepository repository;

    @Test
    void shouldSearchProductsByName() {

        repository.save(
                new Product("Alpha Drill", "TOOLS", 100.0, true));

        repository.save(
                new Product("Beta Laptop", "ELECTRONICS", 800.0, true));

        Page<Product> result = repository.searchProducts(
                "alpha",
                null,
                PageRequest.of(0, 10)
        );

        assertEquals(1, result.getTotalElements());
        assertEquals("Alpha Drill",
                result.getContent().get(0).getName());
    }

    @Test
    void shouldFilterProductsByCategory() {

        repository.save(
                new Product("Alpha Drill", "TOOLS", 100.0, true));

        repository.save(
                new Product("Alpha Notebook", "OFFICE", 25.0, true));

        Page<Product> result = repository.searchProducts(
                "alpha",
                "TOOLS",
                PageRequest.of(0, 10)
        );

        assertEquals(1, result.getTotalElements());
        assertEquals("TOOLS",
                result.getContent().get(0).getCategory());
    }

    @Test
    void shouldIgnoreInactiveProducts() {

        repository.save(
                new Product("Alpha Drill", "TOOLS", 100.0, false));

        Page<Product> result = repository.searchProducts(
                "alpha",
                null,
                PageRequest.of(0, 10)
        );

        assertEquals(0, result.getTotalElements());
    }

    @Test
    void shouldReturnEmptyWhenProductNotFound() {

        Page<Product> result = repository.searchProducts(
                "unknown",
                null,
                PageRequest.of(0, 10)
        );

        assertTrue(result.isEmpty());
    }
}
