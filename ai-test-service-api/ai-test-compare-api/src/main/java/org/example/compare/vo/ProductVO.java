package org.example.compare.vo;

import java.math.BigDecimal;
import java.util.Map;

public class ProductVO {

    private Long id;
    private String name;
    private String platform;
    private BigDecimal price;
    private Map<String, String> specJson;
    private String url;
    private String imageUrl;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getPlatform() { return platform; }
    public void setPlatform(String platform) { this.platform = platform; }
    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }
    public Map<String, String> getSpecJson() { return specJson; }
    public void setSpecJson(Map<String, String> specJson) { this.specJson = specJson; }
    public String getUrl() { return url; }
    public void setUrl(String url) { this.url = url; }
    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
}
