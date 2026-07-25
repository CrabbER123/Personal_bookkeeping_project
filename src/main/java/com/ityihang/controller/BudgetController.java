package com.ityihang.controller;

import com.ityihang.dto.BudgetRequest;
import com.ityihang.dto.BudgetResponse;
import com.ityihang.pojo.Result;
import com.ityihang.service.BudgetService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/budgets")
@Slf4j
public class BudgetController {

    private final BudgetService budgetService;

    public BudgetController(BudgetService budgetService) {
        this.budgetService = budgetService;
    }

    @PostMapping
    public Result setBudget(@RequestBody BudgetRequest request, @RequestAttribute Integer userId) {
        budgetService.setBudget(request, userId);
        return Result.success();
    }

    @GetMapping
    public Result getMonthlyBudgets(@RequestParam Integer month, @RequestParam Integer year, @RequestAttribute Integer userId) {
        List<BudgetResponse> budgets = budgetService.getMonthlyBudgets(userId, month, year);
        return Result.success(budgets);
    }

    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Integer id) {
        budgetService.delete(id);
        return Result.success();
    }
}