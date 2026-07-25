package com.ityihang.controller;

import com.ityihang.dto.MonthlyStatsResponse;
import com.ityihang.pojo.Result;
import com.ityihang.pojo.Transaction;
import com.ityihang.service.TransactionService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/transactions")
@Slf4j

public class TransactionController {

    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @PostMapping
    public Result insert(@RequestBody Transaction transaction , @RequestAttribute Integer userId){
        log.info("添加账单:{}",transaction);
        transactionService.add(transaction,userId);
        return Result.success();
    }

    @GetMapping
    public Result list(@RequestAttribute Integer userId){
        log.info("查询所有");
        List<Transaction> transactionList = transactionService.findAll(userId);
        return Result.success(transactionList);
    }

    @GetMapping("/{type}")
    public Result findByType(@PathVariable String type , @RequestAttribute Integer userId){
            log.info("根据分类查找:{}",type);
            List<Transaction> transactionList = transactionService.findByType(type,userId);
            return Result.success(transactionList);
    }

    @PutMapping("/{id}")
    public Result updateById(@RequestBody Transaction transaction, @RequestAttribute Integer userId){
        log.info("根据id修改:{}",transaction.getId());
        transaction.setUserId(userId);
        transactionService.updateById(transaction);
        return Result.success();
    }

    @DeleteMapping("/{id}")
    public Result deleteById(@PathVariable Integer id){
        log.info("根据id删除:{}",id);
        transactionService.deleteById(id);
        return Result.success();
    }



    @GetMapping("/stats")
    public Result getMonthlyStats(@RequestParam Integer month,
                                  @RequestParam Integer year,
                                  @RequestAttribute Integer userId){
        log.info("月度统计:{}年{}月",year,month);
        MonthlyStatsResponse stats = transactionService.getMonthlyStats(month,year,userId);
        return Result.success(stats);


    }


}
