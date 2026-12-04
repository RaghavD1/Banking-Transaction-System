# Sample Application Logs

The application uses structured logs to record transaction activities, successful operations, and failures.

## 1. Successful Deposit

```text
INFO  TransactionService - Deposit initiated. Transaction ID: TXN1001
INFO  TransactionService - Deposit successful. Account: 1000000001, Amount: 5000
```

## 2. Successful Withdrawal

```text
INFO  TransactionService - Withdrawal initiated. Transaction ID: TXN1002
INFO  TransactionService - Withdrawal successful. Account: 1000000001, Amount: 2000
```

## 3. Insufficient Balance

```text
WARN  TransactionService - Withdrawal failed. Transaction ID: TXN1003
WARN  TransactionService - Reason: Insufficient balance
```

## 4. Duplicate Transaction

```text
WARN  TransactionService - Duplicate transaction detected. Transaction ID: TXN1001
```

## 5. Concurrent Transaction Processing

```text
INFO  ConcurrencyTestService - Concurrent withdrawal test started
INFO  ConcurrencyTestService - Withdrawal results collected
INFO  ConcurrencyTestService - Only one withdrawal succeeded
```

These logs help track transaction execution, identify failures, and understand the behaviour of the system during concurrent operations.

*Note: These are illustrative sample log entries for documentation.*