package com.ityihang.service;

import com.ityihang.dto.BudgetRequest;
import com.ityihang.dto.BudgetResponse;

import java.util.List;

public interface BudgetService {
    void setBudget(BudgetRequest request, Integer userId);
    List<BudgetResponse> getMonthlyBudgets(Integer userId, Integer month, Integer year);
    void delete(Integer id);
}