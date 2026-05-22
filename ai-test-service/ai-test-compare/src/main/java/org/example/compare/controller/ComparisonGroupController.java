package org.example.compare.controller;

import org.example.compare.entity.ComparisonGroup;
import org.example.compare.service.ComparisonGroupService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/comparison-groups")
public class ComparisonGroupController {

    private final ComparisonGroupService groupService;

    public ComparisonGroupController(ComparisonGroupService groupService) {
        this.groupService = groupService;
    }

    @PostMapping
    public ComparisonGroup create(@RequestBody Map<String, Object> body) {
        Long userId = Long.valueOf(body.get("userId").toString());
        String name = (String) body.get("name");
        @SuppressWarnings("unchecked")
        List<Integer> rawIds = (List<Integer>) body.get("productIds");
        List<Long> productIds = rawIds.stream().map(Long::valueOf).collect(Collectors.toList());
        return groupService.create(userId, name, productIds);
    }

    @GetMapping
    public List<ComparisonGroup> list(@RequestParam("userId") Long userId) {
        return groupService.listByUser(userId);
    }

    @GetMapping("/{id}")
    public ComparisonGroup getDetail(@PathVariable Long id) {
        return groupService.getDetail(id);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        groupService.delete(id);
    }
}
