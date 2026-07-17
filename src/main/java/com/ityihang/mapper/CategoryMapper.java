package com.ityihang.mapper;

import com.ityihang.pojo.Category;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface CategoryMapper {

    @Insert("insert into category(user_id, name, type, sort_order) VALUES " +
            "(#{userId},#{name},#{type},#{sortOrder})")
    void add(Category category);

    @Select("select * from category where id = #{id} order by sort_order")
    List<Category> findById(Integer id);

    @Update("update category set name = #{name},type = #{type},sort_order=#{sortOrder} where id = #{id}")
    void update(Category category);

    @Delete("delete from category where id = #{id}")
    void deleteById(Integer id);

    List<Category> findByUserId(@Param("userId") Integer userId, @Param("type") String type);

    @Select("select max(sort_order) from category where user_id = #{userId}")
    Integer selectMaxOrder(Integer userId);
}
