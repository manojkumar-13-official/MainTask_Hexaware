CREATE DATABASE bank_guard_db;
USE bank_guard_db;

CREATE TABLE accounts (
    account_id INT PRIMARY KEY,
    account_type VARCHAR(20) NOT NULL,
    balance DECIMAL(12,2) NOT NULL DEFAULT 0.00,
    last_txn_date DATETIME NULL
);

CREATE TABLE account_transaction (
    txn_id INT PRIMARY KEY,
    account_id INT NOT NULL,
    amount DECIMAL(12,2) NOT NULL,
    txn_date DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_txn_account
        FOREIGN KEY (account_id) REFERENCES accounts(account_id)
);

INSERT INTO accounts (account_id, account_type, balance, last_txn_date) VALUES
(1, 'SAVINGS', 1500.00, '2026-11-01 10:00:00'),
(2, 'SAVINGS', 2500.00, '2026-11-05 14:30:00'),
(3, 'SAVINGS', 500.00,  '2026-11-10 09:15:00'),
(4, 'CHECKING', 1200.00, '2026-11-12 16:45:00'),
(5, 'SAVINGS', 4000.00, '2026-11-20 11:20:00');

INSERT INTO account_transaction (txn_id, account_id, amount, txn_date) VALUES
(101, 1, 1500.00, '2026-11-01 10:00:00'),
(102, 2, 2500.00, '2026-11-05 14:30:00'),
(103, 3, 500.00,  '2026-11-10 09:15:00'),
(104, 4, 1200.00, '2026-11-12 16:45:00'),
(105, 5, 4000.00, '2026-11-20 11:20:00');


USE bank_guard_db;

CREATE TABLE account_transaction_audit (
    audit_id INT AUTO_INCREMENT PRIMARY KEY,
    action_type VARCHAR(10) NOT NULL,
    txn_id INT,
    account_id INT,
    old_amount DECIMAL(12,2),
    new_amount DECIMAL(12,2),
    changed_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

DELIMITER //

-- Task 1 & Task 5: Audit log (INSERT, UPDATE, DELETE) + derived last_txn_date maintenance
CREATE TRIGGER trg_txn_after_insert
AFTER INSERT ON account_transaction
FOR EACH ROW
BEGIN
    INSERT INTO account_transaction_audit (action_type, txn_id, account_id, old_amount, new_amount)
    VALUES ('INSERT', NEW.txn_id, NEW.account_id, NULL, NEW.amount);

    UPDATE accounts
    SET last_txn_date = NEW.txn_date
    WHERE account_id = NEW.account_id;
END //

CREATE TRIGGER trg_txn_after_update
AFTER UPDATE ON account_transaction
FOR EACH ROW
BEGIN
    INSERT INTO account_transaction_audit (action_type, txn_id, account_id, old_amount, new_amount)
    VALUES ('UPDATE', NEW.txn_id, NEW.account_id, OLD.amount, NEW.amount);

    UPDATE accounts
    SET last_txn_date = NEW.txn_date
    WHERE account_id = NEW.account_id;
END //

CREATE TRIGGER trg_txn_after_delete
AFTER DELETE ON account_transaction
FOR EACH ROW
BEGIN
    INSERT INTO account_transaction_audit (action_type, txn_id, account_id, old_amount, new_amount)
    VALUES ('DELETE', OLD.txn_id, OLD.account_id, OLD.amount, NULL);
END //

-- Task 2: Prevent negative balance on SAVINGS accounts
CREATE TRIGGER trg_accounts_before_update_balance
BEFORE UPDATE ON accounts
FOR EACH ROW
BEGIN
    IF NEW.account_type = 'SAVINGS' AND NEW.balance < 0 THEN
        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'Savings account balance cannot be negative.';
    END IF;
END //

DELIMITER ;