CREATE TABLE tb_product(
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(80) NOT NULL,
    description TEXT,
    price NUMERIC(10, 2) NOT NULL CHECK (price > 0),
    barcode VARCHAR(50) UNIQUE,
    stock_quantity INTEGER NOT NULL CHECK (stock_quantity >= 0),
    version BIGINT NOT NULL DEFAULT 0
);