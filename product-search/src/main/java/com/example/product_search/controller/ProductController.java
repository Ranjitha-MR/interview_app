
package com.example.product_search.controller;

import com.example.product_search.entity.Product;
import com.example.product_search.service.ProductService;

import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Page;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.constraints.Size;
import org.springframework.validation.annotation.Validated;

@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins = "http://localhost:5173")
@Tag(name = "Product API", description = "Product search operations")
@Validated
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    @GetMapping("/search")
    @Operation(
            summary = "Search products",
            description = "Search products by name and category with pagination"
    )
    public Page<Product> searchProducts(

            @Parameter(description = "Product name prefix")
            @RequestParam(defaultValue = "")
            @Size(max = 79, message = "Search name must be less than 80 characters")
            String name,

            @Parameter(description = "Product category")
            @RequestParam(required = false) String category,

            @Parameter(description = "Page number, starting from 0")
            @RequestParam(defaultValue = "0") int page,

            @Parameter(description = "Page size, maximum 100")
            @RequestParam(defaultValue = "10") int size
    ) {

        if (page < 0 || size < 1 || size > 100) {
            throw new IllegalArgumentException(
                    "Invalid page or size"
            );
        }

        return service.searchProducts(
                name, category, page, size
        );
    }
}
