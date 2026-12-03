CREATE TABLE IF NOT EXISTS product (
 id BIGSERIAL PRIMARY KEY, name VARCHAR(255) NOT NULL, description VARCHAR(2000), price NUMERIC(12,2) NOT NULL,
 promotional_price NUMERIC(12,2), stock INTEGER NOT NULL DEFAULT 0, category VARCHAR(255), image_url VARCHAR(1000), seller_name VARCHAR(255)
);
CREATE TABLE IF NOT EXISTS customer_orders (
 id BIGSERIAL PRIMARY KEY, customer_name VARCHAR(255), phone VARCHAR(255), address VARCHAR(1000), payment_method VARCHAR(100),
 status VARCHAR(100), total NUMERIC(12,2), created_at TIMESTAMP, items_json VARCHAR(5000)
);
