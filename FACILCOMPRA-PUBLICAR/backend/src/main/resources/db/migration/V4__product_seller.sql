
ALTER TABLE product
ADD COLUMN seller_id BIGINT;

ALTER TABLE product
ADD CONSTRAINT fk_product_seller
FOREIGN KEY (seller_id)
REFERENCES app_users(id);

CREATE INDEX idx_product_seller
ON product(seller_id);
