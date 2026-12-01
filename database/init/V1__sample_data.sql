CREATE TABLE IF NOT EXISTS sample_payment (
    id BIGSERIAL PRIMARY KEY,
    transaction_ref VARCHAR(40) NOT NULL,
    customer_ref VARCHAR(40) NOT NULL,
    amount NUMERIC(12,2) NOT NULL CHECK (amount >= 0),
    status VARCHAR(20) NOT NULL,
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

INSERT INTO sample_payment (transaction_ref, customer_ref, amount, status, created_at) VALUES
('TXN-1001','CUS-001',1250.00,'SUCCESS',NOW() - INTERVAL '2 hours'),
('TXN-1002','CUS-002',899.00,'FAILED',NOW() - INTERVAL '90 minutes'),
('TXN-1003','CUS-003',2500.00,'FAILED',NOW() - INTERVAL '60 minutes'),
('TXN-1004','CUS-001',1250.00,'SUCCESS',NOW() - INTERVAL '45 minutes'),
('TXN-1005','CUS-004',430.00,'PENDING',NOW() - INTERVAL '20 minutes'),
('TXN-1005','CUS-004',430.00,'FAILED',NOW() - INTERVAL '10 minutes')
ON CONFLICT DO NOTHING;
