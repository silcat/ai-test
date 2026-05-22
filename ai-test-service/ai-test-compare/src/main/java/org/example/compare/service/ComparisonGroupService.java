package org.example.compare.service;

import org.example.compare.entity.ComparisonGroup;
import java.util.List;

public interface ComparisonGroupService {
    ComparisonGroup create(Long userId, String name, List<Long> productIds);
    List<ComparisonGroup> listByUser(Long userId);
    ComparisonGroup getDetail(Long groupId);
    void delete(Long groupId);
}
