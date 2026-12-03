ALTER TABLE customer_orders ADD COLUMN customer_email VARCHAR(190);
CREATE INDEX idx_customer_orders_email ON customer_orders(customer_email);
