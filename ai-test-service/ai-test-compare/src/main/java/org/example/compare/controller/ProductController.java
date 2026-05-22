package org.example.compare.controller;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.compare.entity.Product;
import org.example.compare.vo.ProductVO;
import org.example.compare.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;
    @Autowired
    private ObjectMapper objectMapper;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/search")
    public List<ProductVO> search(@RequestParam("q") String keyword) {
        return productService.search(keyword).stream()
                .map(this::toVO)
                .collect(Collectors.toList());
    }

    private ProductVO toVO(Product product) {
        ProductVO vo = new ProductVO();
        vo.setId(product.getId());
        vo.setName(product.getName());
        vo.setPlatform(product.getPlatform());
        vo.setPrice(product.getPrice());
        vo.setUrl(product.getUrl());
        vo.setImageUrl(product.getImageUrl());
        if (product.getSpecJson() != null && !product.getSpecJson().isEmpty()) {
            try {
                Map<String, String> specMap = objectMapper.readValue(
                        product.getSpecJson(), new TypeReference<Map<String, String>>() {});
                vo.setSpecJson(specMap);
            } catch (Exception e) {
                vo.setSpecJson(null);
            }
        }
        return vo;
    }
}
