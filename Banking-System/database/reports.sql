
-- 1. TOP 10 ACCOUNTS BY TRANSACTION VOLUME

SELECT
    a.account_number,
    c.name AS customer_name,
    COUNT(bt.id) AS total_transactions,
    COALESCE(SUM(bt.amount), 0) AS total_transaction_amount
FROM account a
JOIN customer c ON a.customer_id = c.id
JOIN bank_transaction bt ON a.id = bt.account_id
GROUP BY a.id, a.account_number, c.name
ORDER BY total_transactions DESC
LIMIT 10;


-- 2. FAILED TRANSACTIONS GROUPED BY FAILURE REASON

SELECT
    failure_reason,
    COUNT(*) AS failure_count,
    SUM(amount) AS total_failed_amount
FROM failed_transaction
GROUP BY failure_reason
ORDER BY failure_count DESC;


-- 3. DAILY TRANSACTION AMOUNT BY TRANSACTION TYPE

SELECT
    DATE(created_at) AS transaction_date,
    type AS transaction_type,
    COUNT(*) AS total_transactions,
    SUM(amount) AS total_amount
FROM bank_transaction
WHERE status = 'SUCCESS'
GROUP BY DATE(created_at), type
ORDER BY transaction_date DESC, type;


-- 4. ACCOUNTS WITH MORE THAN N TRANSACTIONS
-- Change 10 to the required threshold.

SELECT
    a.account_number,
    c.name AS customer_name,
    COUNT(bt.id) AS total_transactions
FROM account a
JOIN customer c ON a.customer_id = c.id
JOIN bank_transaction bt ON a.id = bt.account_id
GROUP BY a.id, a.account_number, c.name
HAVING COUNT(bt.id) > 10
ORDER BY total_transactions DESC;


-- 5. COMPLETE TRANSACTION HISTORY FOR A CUSTOMER
-- Change customer ID 1 as required.

SELECT
    c.id AS customer_id,
    c.name AS customer_name,
    a.account_number,
    bt.transaction_id,
    bt.type AS transaction_type,
    bt.amount,
    bt.status,
    bt.failure_reason,
    bt.created_at
FROM customer c
JOIN account a ON c.id = a.customer_id
JOIN bank_transaction bt ON a.id = bt.account_id
WHERE c.id = 1
ORDER BY bt.created_at DESC;
