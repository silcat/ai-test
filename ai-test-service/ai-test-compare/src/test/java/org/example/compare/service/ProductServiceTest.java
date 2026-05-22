package org.example.compare.service;

import org.example.compare.entity.Product;
import org.example.compare.mapper.PriceSnapshotMapper;
import org.example.compare.mapper.ProductMapper;
import org.example.compare.service.CrawlQueueService;
import org.example.compare.service.impl.ProductServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductMapper productMapper;

    @Mock
    private CrawlQueueService crawlQueueService;

    @Mock
    private PriceSnapshotMapper priceSnapshotMapper;

    private ProductService productService;

    @BeforeEach
    void setUp() {
        productService = new ProductServiceImpl(productMapper, crawlQueueService, priceSnapshotMapper);
    }

    @Test
    void shouldReturnProductsMatchingKeyword() {
        Product p1 = new Product();
        p1.setId(1L);
        p1.setName("iPhone 16 Pro Max 256G");
        p1.setPlatform("jd");
        p1.setPrice(new BigDecimal("9499"));

        when(productMapper.searchByKeyword("iPhone")).thenReturn(Collections.singletonList(p1));

        List<Product> result = productService.search("iPhone");

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getName()).contains("iPhone");
    }

    @Test
    void shouldSaveProduct() {
        Product p = new Product();
        p.setName("Test");
        when(productMapper.insert(any())).thenReturn(1);

        productService.save(p);

        verify(productMapper).insert(p);
    }

    @Test
    void shouldRefreshPrice() {
        Product p = new Product();
        p.setId(1L);
        p.setPrice(new BigDecimal("1000"));
        when(productMapper.selectById(1L)).thenReturn(p);

        productService.refreshPrice(1L, new BigDecimal("900"));

        assertThat(p.getPrice()).isEqualByComparingTo(new BigDecimal("900"));
        verify(productMapper).updateById(p);
    }
}
