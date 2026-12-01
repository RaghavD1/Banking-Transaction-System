
package com.newgen.banking.service;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.*;

@Service
public class ConcurrencyTestService {

    private final TransactionService transactionService;

    public ConcurrencyTestService(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    // CONCURRENT WITHDRAWALS
    public List<String> testConcurrentWithdrawals(
            String accountNumber,
            BigDecimal amount1,
            BigDecimal amount2) throws InterruptedException, ExecutionException {

        ExecutorService executor = Executors.newFixedThreadPool(2);
        CountDownLatch startLatch = new CountDownLatch(1);

        try {
            Callable<String> task1 = () -> {
                startLatch.await();

                try {
                    transactionService.withdraw(
                            accountNumber,
                            amount1,
                            "CONCURRENT-" + UUID.randomUUID()
                    );

                    return "Thread 1: Withdrawal successful";

                } catch (RuntimeException exception) {
                    return "Thread 1: Withdrawal failed - "
                            + exception.getMessage();
                }
            };

            Callable<String> task2 = () -> {
                startLatch.await();

                try {
                    transactionService.withdraw(
                            accountNumber,
                            amount2,
                            "CONCURRENT-" + UUID.randomUUID()
                    );

                    return "Thread 2: Withdrawal successful";

                } catch (RuntimeException exception) {
                    return "Thread 2: Withdrawal failed - "
                            + exception.getMessage();
                }
            };

            Future<String> result1 = executor.submit(task1);
            Future<String> result2 = executor.submit(task2);

            startLatch.countDown();

            return Arrays.asList(result1.get(), result2.get());

        } finally {
            executor.shutdown();
        }
    }

    // CONCURRENT DUPLICATE DEPOSITS
    public List<String> testConcurrentDuplicateDeposits(
            String accountNumber,
            BigDecimal amount,
            String transactionId)
            throws InterruptedException, ExecutionException {

        ExecutorService executor = Executors.newFixedThreadPool(2);
        CountDownLatch startLatch = new CountDownLatch(1);

        try {
            Callable<String> task = () -> {
                startLatch.await();

                try {
                    transactionService.deposit(
                            accountNumber,
                            amount,
                            transactionId
                    );

                    return "Deposit successful";

                } catch (RuntimeException exception) {
                    return "Deposit failed - " + exception.getMessage();
                }
            };

            Future<String> result1 = executor.submit(task);
            Future<String> result2 = executor.submit(task);

            startLatch.countDown();

            return Arrays.asList(result1.get(), result2.get());

        } finally {
            executor.shutdown();
        }
    }
}
