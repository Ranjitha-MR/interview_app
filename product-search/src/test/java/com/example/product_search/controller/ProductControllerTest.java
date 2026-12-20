
package com.example.product_search.controller;

import com.example.product_search.entity.Product;
import com.example.product_search.service.ProductService;

import org.junit.jupiter.api.Test;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;

import java.util.List;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ProductController.class)
@ActiveProfiles("test")
class ProductControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ProductService service;

    @Test
    void shouldSearchProductsSuccessfully() throws Exception {

        Product product = new Product(
                "Alpha Drill", "TOOLS", 100.0, true);

        Page<Product> result =
                new PageImpl<>(List.of(product));

        when(service.searchProducts(
                "alpha", null, 0, 10
        )).thenReturn(result);

        mockMvc.perform(get("/api/products/search")
                        .param("name", "alpha")
                        .param("page", "0")
                        .param("size", "10"))

                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content[0].name")
                        .value("Alpha Drill"))
                .andExpect(jsonPath("$.content[0].category")
                        .value("TOOLS"))
                .andExpect(jsonPath("$.totalElements")
                        .value(1));
    }

    @Test
    void shouldFilterProductsByCategory() throws Exception {

        when(service.searchProducts(
                "alpha", "TOOLS", 0, 10
        )).thenReturn(Page.empty());

        mockMvc.perform(get("/api/products/search")
                        .param("name", "alpha")
                        .param("category", "TOOLS"))

                .andExpect(status().isOk())
                .andExpect(jsonPath("$.totalElements")
                        .value(0));

        verify(service).searchProducts(
                "alpha", "TOOLS", 0, 10);
    }

    @Test
    void shouldReturnEmptyResults() throws Exception {

        when(service.searchProducts(
                "unknown", null, 0, 10
        )).thenReturn(Page.empty());

        mockMvc.perform(get("/api/products/search")
                        .param("name", "unknown"))

                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content").isEmpty())
                .andExpect(jsonPath("$.totalElements")
                        .value(0));
    }
}
