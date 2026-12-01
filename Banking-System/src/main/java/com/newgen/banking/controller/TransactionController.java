
package com.newgen.banking.controller;

import com.newgen.banking.entity.BankTransaction;
import com.newgen.banking.service.TransactionService;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    // DEPOSIT
    @PostMapping("/deposit")
    public BankTransaction deposit(
            @RequestParam String accountNumber,
            @RequestParam BigDecimal amount,
            @RequestParam String transactionId) {

        return transactionService.deposit(
                accountNumber, amount, transactionId);
    }

    // WITHDRAW
    @PostMapping("/withdraw")
    public BankTransaction withdraw(
            @RequestParam String accountNumber,
            @RequestParam BigDecimal amount,
            @RequestParam String transactionId) {

        return transactionService.withdraw(
                accountNumber, amount, transactionId);
    }

    // TRANSFER
    @PostMapping("/transfer")
    public BankTransaction transfer(
            @RequestParam String fromAccountNumber,
            @RequestParam String toAccountNumber,
            @RequestParam BigDecimal amount,
            @RequestParam String transactionId) {

        return transactionService.transfer(
                fromAccountNumber, toAccountNumber, amount, transactionId);
    }

    // GET TRANSACTION HISTORY
    @GetMapping("/history/{accountNumber}")
    public List<BankTransaction> getTransactionHistory(
            @PathVariable String accountNumber) {

        return transactionService.getTransactionHistory(accountNumber);
    }
}
