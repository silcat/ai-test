package org.example.compare.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.example.compare.entity.Product;
import java.util.List;

public interface ProductMapper extends BaseMapper<Product> {

    @Select("SELECT * FROM product WHERE MATCH(name) AGAINST(#{keyword} IN NATURAL LANGUAGE MODE)")
    List<Product> searchByKeyword(@Param("keyword") String keyword);
}
