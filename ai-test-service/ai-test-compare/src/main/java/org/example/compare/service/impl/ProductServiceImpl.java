package org.example.compare.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.example.compare.entity.PriceSnapshot;
import org.example.compare.entity.Product;
import org.example.compare.mapper.PriceSnapshotMapper;
import org.example.compare.mapper.ProductMapper;
import org.example.compare.service.CrawlQueueService;
import org.example.compare.service.ProductService;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductMapper productMapper;
    private final CrawlQueueService crawlQueueService;
    private final PriceSnapshotMapper priceSnapshotMapper;

    public ProductServiceImpl(ProductMapper productMapper, CrawlQueueService crawlQueueService,
                              PriceSnapshotMapper priceSnapshotMapper) {
        this.productMapper = productMapper;
        this.crawlQueueService = crawlQueueService;
        this.priceSnapshotMapper = priceSnapshotMapper;
    }

    @Override
    public List<Product> search(String keyword) {
        List<Product> results = productMapper.searchByKeyword(keyword);
        if (results.isEmpty()) {
            crawlQueueService.enqueue(keyword);
        }
        return results;
    }

    @Override
    public Product save(Product product) {
        Product existing = productMapper.selectOne(
                new LambdaQueryWrapper<Product>()
                        .eq(Product::getName, product.getName())
                        .eq(Product::getPlatform, product.getPlatform()));
        if (existing != null) {
            existing.setPrice(product.getPrice());
            productMapper.updateById(existing);
            return existing;
        }
        productMapper.insert(product);
        return product;
    }

    @Override
    public void refreshPrice(Long productId, BigDecimal newPrice) {
        Product p = productMapper.selectById(productId);
        if (p != null) {
            p.setPrice(newPrice);
            productMapper.updateById(p);
            PriceSnapshot snapshot = new PriceSnapshot();
            snapshot.setProductId(productId);
            snapshot.setPrice(newPrice);
            snapshot.setCapturedAt(LocalDateTime.now());
            priceSnapshotMapper.insert(snapshot);
        }
    }
}
