package org.example.compare.controller;

import org.example.compare.entity.Product;
import org.example.compare.service.ProductService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(ProductController.class)
class ProductControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ProductService productService;

    @Test
    void shouldReturnProductsForKeyword() throws Exception {
        Product p = new Product();
        p.setId(1L);
        p.setName("iPhone 16");
        p.setPlatform("jd");
        p.setPrice(new BigDecimal("9499"));

        when(productService.search("iPhone")).thenReturn(Collections.singletonList(p));

        mockMvc.perform(get("/api/products/search").param("q", "iPhone"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("iPhone 16"))
                .andExpect(jsonPath("$[0].platform").value("jd"));
    }
}
