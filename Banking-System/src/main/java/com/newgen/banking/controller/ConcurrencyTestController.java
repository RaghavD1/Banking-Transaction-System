
package com.newgen.banking.controller;

import com.newgen.banking.service.ConcurrencyTestService;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.concurrent.ExecutionException;

@RestController
@RequestMapping("/api/concurrency")
public class ConcurrencyTestController {

    private final ConcurrencyTestService concurrencyTestService;

    public ConcurrencyTestController(
            ConcurrencyTestService concurrencyTestService) {
        this.concurrencyTestService = concurrencyTestService;
    }

    @PostMapping("/withdrawals")
    public List<String> testConcurrentWithdrawals(
            @RequestParam String accountNumber,
            @RequestParam BigDecimal amount1,
            @RequestParam BigDecimal amount2)
            throws InterruptedException, ExecutionException {

        return concurrencyTestService.testConcurrentWithdrawals(
                accountNumber, amount1, amount2);
    }

    @PostMapping("/duplicate-deposits")
    public List<String> testConcurrentDuplicateDeposits(
            @RequestParam String accountNumber,
            @RequestParam BigDecimal amount,
            @RequestParam String transactionId)
            throws InterruptedException, ExecutionException {

        return concurrencyTestService.testConcurrentDuplicateDeposits(
                accountNumber, amount, transactionId);
    }
}
