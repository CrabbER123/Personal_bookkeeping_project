package com.ityihang.mapper;

import com.ityihang.pojo.Budget;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface BudgetMapper {

    @Insert("insert into budget(user_id, category_id, amount, month, year, created_at) VALUES " +
            "(#{userId},#{categoryId},#{amount},#{month},#{year},#{createdAt})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void add(Budget budget);

    @Update("update budget set amount = #{amount} where id = #{id}")
    void update(Budget budget);

    @Delete("delete from budget where id = #{id}")
    void deleteById(Integer id);

    List<Budget> findByMonth(@Param("userId") Integer userId, @Param("month") Integer month, @Param("year") Integer year);

   @Select("select * from budget where user_id = #{userId} and category_id = #{categoryId} and month = #{month} and year = #{year} limit 1")
   Budget findByCategoryAndMonth(@Param("userId") Integer userId, @Param("categoryId") Integer categoryId, @Param("month") Integer month, @Param("year") Integer year);
 
     @Select("select * from budget where user_id = #{userId} and category_id is null and month = #{month} and year = #{year} limit 1")
     Budget findGlobalBudget(@Param("userId") Integer userId, @Param("month") Integer month, @Param("year") Integer year);
}
