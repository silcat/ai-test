package org.example.compare.service.impl;

import org.example.compare.entity.ComparisonGroup;
import org.example.compare.entity.ComparisonItem;
import org.example.compare.entity.Product;
import org.example.compare.mapper.ComparisonGroupMapper;
import org.example.compare.mapper.ComparisonItemMapper;
import org.example.compare.service.ComparisonGroupService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ComparisonGroupServiceImpl implements ComparisonGroupService {

    private final ComparisonGroupMapper groupMapper;
    private final ComparisonItemMapper itemMapper;

    public ComparisonGroupServiceImpl(ComparisonGroupMapper groupMapper, ComparisonItemMapper itemMapper) {
        this.groupMapper = groupMapper;
        this.itemMapper = itemMapper;
    }

    @Override
    @Transactional
    public ComparisonGroup create(Long userId, String name, List<Long> productIds) {
        ComparisonGroup group = new ComparisonGroup();
        group.setUserId(userId);
        group.setName(name);
        groupMapper.insert(group);

        for (int i = 0; i < productIds.size(); i++) {
            ComparisonItem item = new ComparisonItem();
            item.setGroupId(group.getId());
            item.setProductId(productIds.get(i));
            item.setSortOrder(i);
            itemMapper.insert(item);
        }
        return group;
    }

    @Override
    public List<ComparisonGroup> listByUser(Long userId) {
        return groupMapper.selectList(
                new com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper<ComparisonGroup>()
                        .eq(ComparisonGroup::getUserId, userId)
                        .orderByDesc(ComparisonGroup::getCreatedAt)
        );
    }

    @Override
    public ComparisonGroup getDetail(Long groupId) {
        ComparisonGroup group = groupMapper.selectById(groupId);
        if (group != null) {
            List<Product> products = groupMapper.findProductsByGroupId(groupId);
            group.setProducts(products);
        }
        return group;
    }

    @Override
    public void delete(Long groupId) {
        groupMapper.deleteById(groupId);
    }
}
