package com.ityihang.service;

import com.ityihang.dto.MonthlyStatsResponse;
import com.ityihang.pojo.Transaction;

import java.util.List;

public interface TransactionService {
    void add(Transaction transaction,Integer userId);

    List<Transaction> findAll(Integer userId);

    List<Transaction> findByType(String type,Integer userId);

    void updateById(Transaction transaction);

    void deleteById(Integer id);

    MonthlyStatsResponse getMonthlyStats(Integer month, Integer year, Integer userId);
}
