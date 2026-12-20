package com.example.product_search.service;

import com.example.product_search.entity.Product;
import com.example.product_search.repository.ProductRepository;

import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

@Service
public class ProductService {

    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public Page<Product> searchProducts(
            String name,
            String category,
            int page,
            int size) {

        String searchName =
                (name == null || name.isBlank())
                        ? null : name.trim();

        String searchCategory =
                (category == null || category.isBlank())
                        ? null : category.trim();

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("name").ascending()
                        .and(Sort.by("id").ascending())
        );

        return repository.searchProducts(
                searchName,
                searchCategory,
                pageable
        );
    }
}
