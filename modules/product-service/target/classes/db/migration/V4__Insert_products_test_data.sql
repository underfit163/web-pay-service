INSERT INTO products (account_number, balance, product_type, user_id)
VALUES ('ACC-001', 10000.00, 'ACCOUNT', 1), -- для admin
       ('CARD-001', 5000.00, 'CARD', 1),    -- для admin
       ('ACC-002', 20000.00, 'ACCOUNT', 2), -- для testuser
       ('CARD-002', 7500.00, 'CARD', 3); -- для guest