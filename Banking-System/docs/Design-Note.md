Banking Transaction System – Design Note
1. Transaction Boundaries
Each deposit, withdrawal, and transfer operation is handled within a database transaction. If an operation fails, the changes are rolled back to prevent incorrect balance updates.


2. Concurrency Handling
Account records are locked while updating balances. This prevents two simultaneous transactions from reading and modifying the same balance incorrectly. During transfers, accounts are locked in a consistent order to reduce the possibility of deadlocks.


3. Idempotency
Every transaction has a unique transaction ID. The system checks whether the ID has already been processed before performing the operation. A unique database constraint provides additional protection against duplicate transactions.


4. Failure Handling
Failed operations are recorded with their transaction ID, account number, amount, and failure reason. This helps maintain a record of unsuccessful transactions without incorrectly updating account balances.


5. Indexing
Indexes are used on frequently searched columns, such as customer IDs, transaction creation dates, and account IDs. These help improve query performance for account lookup and transaction history.


6. Testing
The system includes unit tests, controller tests, concurrency tests, and a performance simulation. These tests help verify transaction correctness, duplicate handling, and system behaviour under multiple workers.