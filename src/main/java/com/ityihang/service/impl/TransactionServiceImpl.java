package com.ityihang.service.impl;

import com.ityihang.dto.CategoryStats;
import com.ityihang.dto.MonthlyStatsResponse;
import com.ityihang.mapper.TransactionMapper;
import com.ityihang.pojo.Transaction;
import com.ityihang.service.TransactionService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
public class TransactionServiceImpl implements TransactionService {
    private final TransactionMapper transactionMapper;

    public TransactionServiceImpl(TransactionMapper transactionMapper){
        this.transactionMapper=transactionMapper;
    }

    @Override
    public void add(Transaction transaction,Integer userId) {
        transaction.setCreatedAt(LocalDateTime.now());
        transaction.setUserId(userId);
        transactionMapper.add(transaction);
    }

    @Override
    public List<Transaction> findAll(Integer userId) {
        return transactionMapper.findAll(userId);
    }

    @Override
    public List<Transaction> findByType(String type, Integer userId) {
        return transactionMapper.findByType(type,userId);
    }

    @Override
    public void updateById(Transaction transaction) {
        transactionMapper.updateById(transaction);
    }

    @Override
    public void deleteById(Integer id) {
        transactionMapper.deleteById(id);
    }

    @Override
    public MonthlyStatsResponse getMonthlyStats(Integer month, Integer year, Integer userId) {

        List<CategoryStats> categoryStatsList = transactionMapper.selectMonthlyStats(month,year,userId);

        BigDecimal totalIncome = BigDecimal.ZERO;
        BigDecimal totalExpense = BigDecimal.ZERO;

        for(CategoryStats stats : categoryStatsList){
            if("income".equals(stats.getType())){
                totalIncome = totalIncome.add(stats.getAmount());
            }else{
                totalExpense=totalExpense.add(stats.getAmount());
            }
        }

        for (CategoryStats stats : categoryStatsList) {
            if("expense".equals(stats.getType())&&totalExpense.compareTo(BigDecimal.ZERO) > 0){
                double pct = stats.getAmount().doubleValue() / totalExpense.doubleValue() * 100;
                stats.setPercentage(Math.round(pct * 10.0) / 10.0);
            }
        }

        return new MonthlyStatsResponse(totalIncome,totalExpense,categoryStatsList);
    }
}
