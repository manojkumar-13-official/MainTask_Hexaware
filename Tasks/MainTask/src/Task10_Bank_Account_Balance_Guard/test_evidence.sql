USE bank_guard_db;

-- A. Verify initial state
SELECT * FROM accounts ORDER BY account_id;
SELECT * FROM account_transaction ORDER BY txn_id;
SELECT * FROM account_transaction_audit ORDER BY audit_id;

-- B. Test AFTER INSERT trigger + derived column last_txn_date
INSERT INTO account_transaction (txn_id, account_id, amount, txn_date)
VALUES (106, 1, 250.00, '2026-11-27 10:30:00');

SELECT account_id, balance, last_txn_date FROM accounts WHERE account_id = 1;
SELECT * FROM account_transaction_audit WHERE txn_id = 106;

-- C. Test AFTER UPDATE trigger on account_transaction
UPDATE account_transaction
SET amount = 300.00, txn_date = '2026-11-27 11:00:00'
WHERE txn_id = 106;

SELECT * FROM account_transaction_audit WHERE txn_id = 106 ORDER BY audit_id;

-- D. Test AFTER DELETE trigger on account_transaction
DELETE FROM account_transaction
WHERE txn_id = 106;

SELECT * FROM account_transaction_audit WHERE txn_id = 106 ORDER BY audit_id;

-- E. Test BEFORE UPDATE trigger on negative SAVINGS balance (expect error on account 3)
UPDATE accounts
SET balance = -50.00
WHERE account_id = 3;

-- F. Task 3: Batch update of 5 accounts where account 3 violates SAVINGS >= 0
START TRANSACTION;

UPDATE accounts
SET balance = CASE account_id
    WHEN 1 THEN balance - 100.00
    WHEN 2 THEN balance - 100.00
    WHEN 3 THEN balance - 999999.00 -- Violates rule for SAVINGS account 3
    WHEN 4 THEN balance - 100.00
    WHEN 5 THEN balance - 100.00
END
WHERE account_id IN (1, 2, 3, 4, 5);

-- Statement fails atomically in MySQL; ROLLBACK ensures all 5 rows remain unchanged
ROLLBACK;

SELECT account_id, account_type, balance, last_txn_date
FROM accounts
ORDER BY account_id;