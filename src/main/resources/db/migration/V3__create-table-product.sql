CREATE TABLE tb_product (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    price NUMERIC(10, 2) NOT NULL,
    barcode VARCHAR(20) NOT NULL UNIQUE,
    stock_quantity INTEGER NOT NULL DEFAULT 0 CHECK (stock_quantity >= 0),
    version BIGINT NOT NULL DEFAULT 0,
    category_id BIGINT NOT NULL REFERENCES tb_category(id)
);