
package com.newgen.banking.service;

import com.newgen.banking.entity.FailedTransaction;
import com.newgen.banking.repository.FailedTransactionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
public class FailedTransactionService {

    private final FailedTransactionRepository failedTransactionRepository;

    public FailedTransactionService(
            FailedTransactionRepository failedTransactionRepository) {
        this.failedTransactionRepository = failedTransactionRepository;
    }

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void recordFailure(
            String transactionId,
            String accountNumber,
            BigDecimal amount,
            String operation,
            String failureReason) {

        if (transactionId == null || transactionId.isBlank()) {
            return;
        }

        if (failedTransactionRepository.existsByTransactionId(transactionId)) {
            return;
        }

        FailedTransaction failedTransaction = new FailedTransaction();

        failedTransaction.setTransactionId(transactionId);
        failedTransaction.setAccountNumber(
                accountNumber == null || accountNumber.isBlank()
                        ? "UNKNOWN" : accountNumber);
        failedTransaction.setAmount(amount);
        failedTransaction.setOperation(operation);
        failedTransaction.setFailureReason(failureReason);

        failedTransactionRepository.save(failedTransaction);
    }

    public List<FailedTransaction> getAllFailedTransactions() {
        return failedTransactionRepository.findAll();
    }
}
