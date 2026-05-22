package org.example.compare.dto;

import java.util.List;

public class CreateGroupRequest {

    private Long userId;
    private String name;
    private List<Long> productIds;

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public List<Long> getProductIds() { return productIds; }
    public void setProductIds(List<Long> productIds) { this.productIds = productIds; }
}
