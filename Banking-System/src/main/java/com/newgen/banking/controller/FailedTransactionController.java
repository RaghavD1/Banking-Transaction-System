
package com.newgen.banking.controller;

import com.newgen.banking.entity.FailedTransaction;
import com.newgen.banking.service.FailedTransactionService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/failed-transactions")
public class FailedTransactionController {

    private final FailedTransactionService failedTransactionService;

    public FailedTransactionController(
            FailedTransactionService failedTransactionService) {
        this.failedTransactionService = failedTransactionService;
    }

    @GetMapping
    public List<FailedTransaction> getAllFailedTransactions() {
        return failedTransactionService.getAllFailedTransactions();
    }
}
