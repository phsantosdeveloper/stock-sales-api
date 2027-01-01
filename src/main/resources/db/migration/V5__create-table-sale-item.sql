CREATE TABLE tb_sale_item (
    id BIGSERIAL PRIMARY KEY,
    sale_id BIGINT NOT NULL REFERENCES tb_sale(id),
    product_id BIGINT NOT NULL REFERENCES tb_product(id),
    quantity INTEGER NOT NULL CHECK (quantity > 0),
    unit_price NUMERIC(10, 2) NOT NULL CHECK (unit_price > 0),
    UNIQUE (sale_id, product_id)
);