
package com.example.product_search.service;

import com.example.product_search.entity.Product;
import com.example.product_search.repository.ProductRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductRepository repository;

    @InjectMocks
    private ProductService service;

    @Test
    void shouldSearchProductsSuccessfully() {

        Product product = new Product(
                "Alpha Drill", "TOOLS", 100.0, true);

        Page<Product> expected =
                new PageImpl<>(List.of(product));

        when(repository.searchProducts(
                eq("alpha"),
                isNull(),
                any(PageRequest.class)
        )).thenReturn(expected);

        Page<Product> result = service.searchProducts(
                "alpha", null, 0, 10);

        assertEquals(1, result.getTotalElements());
        assertEquals("Alpha Drill",
                result.getContent().get(0).getName());

        verify(repository, times(1))
                .searchProducts(
                        eq("alpha"),
                        isNull(),
                        any(PageRequest.class)
                );
    }

    @Test
    void shouldTrimSearchInput() {

        when(repository.searchProducts(
                eq("alpha"),
                isNull(),
                any(PageRequest.class)
        )).thenReturn(Page.empty());

        service.searchProducts(" alpha ", null, 0, 10);

        verify(repository).searchProducts(
                eq("alpha"),
                isNull(),
                any(PageRequest.class)
        );
    }

    @Test
    void shouldPassCategoryToRepository() {

        when(repository.searchProducts(
                eq("alpha"),
                eq("TOOLS"),
                any(PageRequest.class)
        )).thenReturn(Page.empty());

        service.searchProducts(
                "alpha", "TOOLS", 0, 10);

        verify(repository).searchProducts(
                eq("alpha"),
                eq("TOOLS"),
                any(PageRequest.class)
        );
    }
}

