
package com.newgen.banking.service;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorCompletionService;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.ExecutionException;

@Service
public class TransactionSimulationService {

    private final TransactionService transactionService;

    public TransactionSimulationService(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    public Map<String, Object> runSimulation(
            String accountNumber,
            int totalTransactions,
            int workers,
            BigDecimal amount) {

        if (totalTransactions <= 0 || workers <= 0
                || amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Invalid simulation parameters");
        }

        ExecutorService executor = Executors.newFixedThreadPool(workers);
        ExecutorCompletionService<Boolean> completionService =
                new ExecutorCompletionService<>(executor);

        long startTime = System.nanoTime();

        int successful = 0;
        int failed = 0;

        try {
            for (int i = 0; i < totalTransactions; i++) {
                final String transactionId = "SIM-" + UUID.randomUUID();

                Callable<Boolean> task = () -> {
                    try {
                        transactionService.deposit(
                                accountNumber, amount, transactionId);
                        return true;
                    } catch (Exception e) {
                        return false;
                    }
                };

                completionService.submit(task);
            }

            for (int i = 0; i < totalTransactions; i++) {
                Future<Boolean> future = completionService.take();

                try {
                    if (future.get()) {
                        successful++;
                    } else {
                        failed++;
                    }
                } catch (ExecutionException e) {
                    failed++;
                }
            }

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Simulation interrupted", e);
        } finally {
            executor.shutdown();
            try {
                if (!executor.awaitTermination(1, TimeUnit.MINUTES)) {
                    executor.shutdownNow();
                }
            } catch (InterruptedException e) {
                executor.shutdownNow();
                Thread.currentThread().interrupt();
            }
        }

        long endTime = System.nanoTime();
        double durationSeconds = (endTime - startTime) / 1_000_000_000.0;
        double tps = successful / durationSeconds;

        Map<String, Object> result = new HashMap<>();
        result.put("totalTransactions", totalTransactions);
        result.put("workers", workers);
        result.put("successfulTransactions", successful);
        result.put("failedTransactions", failed);
        result.put("durationSeconds", durationSeconds);
        result.put("transactionsPerSecond", tps);

        return result;
    }
}
