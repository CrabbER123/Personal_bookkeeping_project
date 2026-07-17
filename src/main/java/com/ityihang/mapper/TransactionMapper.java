package com.ityihang.mapper;

import com.ityihang.dto.CategoryStats;
import com.ityihang.dto.MonthlyStatsResponse;
import com.ityihang.pojo.Transaction;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface TransactionMapper {

    @Insert("insert into transaction(user_id, category_id, amount, type, note, transaction_date,created_at) VALUES " +
            "(#{userId},#{categoryId},#{amount},#{type},#{note},#{transactionDate},#{createdAt})")
    @Options(useGeneratedKeys = true,keyProperty = "id")
    void add(Transaction transaction);

    List<Transaction> findAll(@Param("userId") Integer userId);

    List<Transaction> findByType(String type , @Param("userId") Integer userId);

    @Update("update transaction set user_id=#{userId},category_id=#{categoryId},amount=#{amount},type=#{type},note=#{note},transaction_date=#{transactionDate}" +
            " where id = #{id}")
    void updateById(Transaction transaction);

    @Delete("delete from transaction where id = #{id}")
    void deleteById(Integer id);

    List<CategoryStats> selectMonthlyStats(@Param("month") Integer month, @Param("year") Integer year, @Param("userId") Integer userId);
}
