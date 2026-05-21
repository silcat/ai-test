package org.example.compare.service;

import org.example.compare.entity.Product;
import java.math.BigDecimal;
import java.util.List;

public interface ProductService {
    List<Product> search(String keyword);
    Product save(Product product);
    void refreshPrice(Long productId, BigDecimal newPrice);
}
