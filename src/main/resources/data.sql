INSERT INTO accounts (
    account_id,
    customer_id,
    account_number,
    account_type,
    balance,
    account_status
)
VALUES
    (1, 101, '1000000001', 'CHECKINGS', 5000.00, 'ACTIVE'),
    (2, 102, '1000000002', 'SAVINGS', 2000.00, 'ACTIVE')
    ON CONFLICT DO NOTHING;