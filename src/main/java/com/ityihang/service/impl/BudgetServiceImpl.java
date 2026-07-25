package com.ityihang.service.impl;

 import com.ityihang.dto.BudgetRequest;
 import org.springframework.transaction.annotation.Transactional;
import com.ityihang.dto.BudgetResponse;
import com.ityihang.mapper.BudgetMapper;
import com.ityihang.pojo.Budget;
import com.ityihang.service.BudgetService;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

 @Service
 @Transactional
public class BudgetServiceImpl implements BudgetService {

    private final BudgetMapper budgetMapper;

    public BudgetServiceImpl(BudgetMapper budgetMapper) {
        this.budgetMapper = budgetMapper;
    }

    @Override
    public void setBudget(BudgetRequest request, Integer userId) {
        Budget existing = null;
        if (request.getCategoryId() != null) {
            existing = budgetMapper.findByCategoryAndMonth(userId, request.getCategoryId(), request.getMonth(), request.getYear());
        } else {
            existing = budgetMapper.findGlobalBudget(userId, request.getMonth(), request.getYear());
        }
        if (existing != null) {
            existing.setAmount(request.getAmount());
            budgetMapper.update(existing);
        } else {
            Budget budget = new Budget();
            budget.setUserId(userId);
            budget.setCategoryId(request.getCategoryId());
            budget.setAmount(request.getAmount());
            budget.setMonth(request.getMonth());
            budget.setYear(request.getYear());
            budget.setCreatedAt(LocalDateTime.now());
            budgetMapper.add(budget);
        }
    }

    @Override
    public List<BudgetResponse> getMonthlyBudgets(Integer userId, Integer month, Integer year) {
        List<Budget> budgets = budgetMapper.findByMonth(userId, month, year);
        List<BudgetResponse> result = new ArrayList<>();
        for (Budget b : budgets) {
            BudgetResponse resp = new BudgetResponse();
            resp.setId(b.getId());
            resp.setCategoryId(b.getCategoryId());
            resp.setCategoryName(b.getCategoryName());
            resp.setAmount(b.getAmount());
            resp.setSpent(b.getSpent() == null ? BigDecimal.ZERO : b.getSpent());
            resp.setRemaining(b.getAmount().subtract(resp.getSpent()));
            resp.setMonth(b.getMonth());
            resp.setYear(b.getYear());
            resp.setOverBudget(resp.getRemaining().compareTo(BigDecimal.ZERO) < 0);
            result.add(resp);
        }
        return result;
    }

    @Override
    public void delete(Integer id) {
        budgetMapper.deleteById(id);
    }
}
