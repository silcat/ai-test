package org.example.compare.vo;

import java.time.LocalDateTime;
import java.util.List;

public class ComparisonGroupVO {

    private Long id;
    private String name;
    private List<ProductVO> products;
    private LocalDateTime createdAt;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public List<ProductVO> getProducts() { return products; }
    public void setProducts(List<ProductVO> products) { this.products = products; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
