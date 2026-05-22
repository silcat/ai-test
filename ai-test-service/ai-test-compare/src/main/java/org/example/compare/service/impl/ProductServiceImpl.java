package org.example.compare.service.impl;

import org.example.compare.entity.Product;
import org.example.compare.mapper.ProductMapper;
import org.example.compare.service.ProductService;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductMapper productMapper;

    public ProductServiceImpl(ProductMapper productMapper) {
        this.productMapper = productMapper;
    }

    @Override
    public List<Product> search(String keyword) {
        return productMapper.searchByKeyword(keyword);
    }

    @Override
    public Product save(Product product) {
        productMapper.insert(product);
        return product;
    }

    @Override
    public void refreshPrice(Long productId, BigDecimal newPrice) {
        Product p = productMapper.selectById(productId);
        if (p != null) {
            p.setPrice(newPrice);
            productMapper.updateById(p);
        }
    }
}
