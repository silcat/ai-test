package org.example.compare.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.example.compare.entity.ComparisonGroup;
import org.example.compare.entity.Product;

import java.util.List;

public interface ComparisonGroupMapper extends BaseMapper<ComparisonGroup> {

    @Select("SELECT p.* FROM product p INNER JOIN comparison_item ci ON p.id = ci.product_id WHERE ci.group_id = #{groupId} ORDER BY ci.sort_order")
    List<Product> findProductsByGroupId(@Param("groupId") Long groupId);
}
