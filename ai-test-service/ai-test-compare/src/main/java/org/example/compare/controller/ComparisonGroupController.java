package org.example.compare.controller;

import org.example.compare.dto.CreateGroupRequest;
import org.example.compare.service.ComparisonGroupService;
import org.example.compare.vo.ComparisonGroupVO;
import org.example.compare.vo.ProductVO;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/comparison-groups")
public class ComparisonGroupController {

    private final ComparisonGroupService groupService;

    public ComparisonGroupController(ComparisonGroupService groupService) {
        this.groupService = groupService;
    }

    @PostMapping
    public ComparisonGroupVO create(@RequestBody CreateGroupRequest body) {
        validateCreateRequest(body);
        Long userId = body.getUserId() != null ? body.getUserId() : 1L;
        return toVO(groupService.create(userId, body.getName(), body.getProductIds()));
    }

    @GetMapping
    public List<ComparisonGroupVO> list(@RequestParam(value = "userId", required = false) Long userId) {
        if (userId == null) {
            userId = 1L;
        }
        return groupService.listByUser(userId).stream()
                .map(this::toVO)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public ComparisonGroupVO getDetail(@PathVariable Long id) {
        return toVO(groupService.getDetail(id));
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        groupService.delete(id);
    }

    private ComparisonGroupVO toVO(org.example.compare.entity.ComparisonGroup group) {
        if (group == null) return null;
        ComparisonGroupVO vo = new ComparisonGroupVO();
        vo.setId(group.getId());
        vo.setName(group.getName());
        vo.setCreatedAt(group.getCreatedAt());
        if (group.getProducts() != null) {
            vo.setProducts(group.getProducts().stream()
                    .map(this::toProductVO)
                    .collect(Collectors.toList()));
        }
        return vo;
    }

    private ProductVO toProductVO(org.example.compare.entity.Product product) {
        ProductVO vo = new ProductVO();
        vo.setId(product.getId());
        vo.setName(product.getName());
        vo.setPlatform(product.getPlatform());
        vo.setPrice(product.getPrice());
        vo.setUrl(product.getUrl());
        vo.setImageUrl(product.getImageUrl());
        return vo;
    }

    private void validateCreateRequest(CreateGroupRequest body) {
        if (body == null) {
            throw new IllegalArgumentException("Request body is required");
        }
        if (body.getName() == null || body.getName().trim().isEmpty()) {
            throw new IllegalArgumentException("Comparison group name is required");
        }
        if (body.getProductIds() == null || body.getProductIds().isEmpty()) {
            throw new IllegalArgumentException("At least one product id is required");
        }
    }
}
