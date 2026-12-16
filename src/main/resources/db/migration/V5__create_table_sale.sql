CREATE TABLE tb_sale(
    id BIGSERIAL PRIMARY KEY,
    seller_id BIGINT NOT NULL REFERENCES tb_user(id),
    moment TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    payment_method VARCHAR(20) NOT NULL CHECK (payment_method IN ('CASH', 'DEBIT_CARD', 'CREDIT_CARD', 'PIX')),
    status VARCHAR(20) NOT NULL CHECK (status IN ('COMPLETED', 'CANCELED')),
    total_value NUMERIC(10, 2) NOT NULL CHECK (total_value > 0)
);

CREATE INDEX idx_sale_seller_id ON tb_sale(seller_id);
CREATE INDEX idx_sale_moment ON tb_sale(moment);