CREATE TABLE tb_product_category(
    product_id BIGINT NOT NULL REFERENCES tb_product(id),
    category_id BIGINT NOT NULL REFERENCES tb_category(id),
    PRIMARY KEY (product_id, category_id)
);

CREATE INDEX idx_product_category_category_id ON
tb_product_category(category_id);