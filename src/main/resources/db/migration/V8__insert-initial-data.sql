INSERT INTO tb_role (authority) VALUES ('ROLE_ADMIN');
INSERT INTO tb_role (authority) VALUES ('ROLE_SELLER');

INSERT INTO tb_user (name, email, phone, birth_date, password) VALUES ('Maria Silva', 'maria@gmail.com', '11988887777', '1990-05-10', '$2a$10$cVI1vy4nkVcAriu.XAIIyO3m9wLLc2oHXKMOb2qOVOiLK0.MRxBr6');
INSERT INTO tb_user (name, email, phone, birth_date, password) VALUES ('Carlos Pereira', 'carlos@gmail.com', '11966665555', '1985-11-03', '$2a$10$cVI1vy4nkVcAriu.XAIIyO3m9wLLc2oHXKMOb2qOVOiLK0.MRxBr6');
INSERT INTO tb_user (name, email, phone, birth_date, password) VALUES ('Joao Souza', 'joao@gmail.com', '11977776666', '1998-08-21', '$2a$10$cVI1vy4nkVcAriu.XAIIyO3m9wLLc2oHXKMOb2qOVOiLK0.MRxBr6');
INSERT INTO tb_user (name, email, phone, birth_date, password) VALUES ('Ana Costa', 'ana@gmail.com', '11955554444', '2000-02-14', '$2a$10$cVI1vy4nkVcAriu.XAIIyO3m9wLLc2oHXKMOb2qOVOiLK0.MRxBr6');
INSERT INTO tb_user (name, email, phone, birth_date, password) VALUES ('Lucas Lima', 'lucas@gmail.com', '11944443333', '1995-07-30', '$2a$10$cVI1vy4nkVcAriu.XAIIyO3m9wLLc2oHXKMOb2qOVOiLK0.MRxBr6');

INSERT INTO tb_user_role (user_id, role_id) VALUES (1, 1);
INSERT INTO tb_user_role (user_id, role_id) VALUES (2, 1);
INSERT INTO tb_user_role (user_id, role_id) VALUES (3, 2);
INSERT INTO tb_user_role (user_id, role_id) VALUES (4, 2);
INSERT INTO tb_user_role (user_id, role_id) VALUES (5, 2);

INSERT INTO tb_category (name) VALUES ('Bebidas');
INSERT INTO tb_category (name) VALUES ('Alimentos');
INSERT INTO tb_category (name) VALUES ('Limpeza');
INSERT INTO tb_category (name) VALUES ('Higiene');

INSERT INTO tb_product (name, price, barcode, stock_quantity, category_id) VALUES ('Refrigerante 2L', 10.00, '7890000000001', 50, 1);
INSERT INTO tb_product (name, price, barcode, stock_quantity, category_id) VALUES ('Suco de Uva 1L', 8.50, '7890000000002', 30, 1);
INSERT INTO tb_product (name, price, barcode, stock_quantity, category_id) VALUES ('Arroz 5kg', 28.90, '7890000000003', 40, 2);
INSERT INTO tb_product (name, price, barcode, stock_quantity, category_id) VALUES ('Feijao 1kg', 8.90, '7890000000004', 60, 2);
INSERT INTO tb_product (name, price, barcode, stock_quantity, category_id) VALUES ('Detergente', 2.99, '7890000000005', 100, 3);
INSERT INTO tb_product (name, price, barcode, stock_quantity, category_id) VALUES ('Sabao em Po 1kg', 12.50, '7890000000006', 25, 3);
INSERT INTO tb_product (name, price, barcode, stock_quantity, category_id) VALUES ('Sabonete', 3.50, '7890000000007', 80, 4);
INSERT INTO tb_product (name, price, barcode, stock_quantity, category_id) VALUES ('Creme Dental', 5.00, '7890000000008', 70, 4);

INSERT INTO tb_sale (moment, status, method_payment, seller_id, total) VALUES ('2026-12-26 10:30:00-03', 'COMPLETED', 'PIX', 3, 48.90);
INSERT INTO tb_sale (moment, status, method_payment, seller_id, total) VALUES ('2026-12-26 15:00:00-03', 'COMPLETED', 'CASH', 4, 21.47);
INSERT INTO tb_sale (moment, status, method_payment, seller_id, total, canceled_at) VALUES ('2026-12-27 09:15:00-03', 'CANCELED', 'CREDIT_CARD', 5, 17.80, '2026-12-27 09:40:00-03');
INSERT INTO tb_sale (moment, status, method_payment, seller_id, total) VALUES ('2026-12-27 11:20:00-03', 'COMPLETED', 'DEBIT_CARD', 3, 84.50);
INSERT INTO tb_sale (moment, status, method_payment, seller_id, total) VALUES ('2026-12-28 14:10:00-03', 'COMPLETED', 'PIX', 4, 24.00);
INSERT INTO tb_sale (moment, status, method_payment, seller_id, total) VALUES ('2026-12-28 16:45:00-03', 'COMPLETED', 'CASH', 5, 25.50);
INSERT INTO tb_sale (moment, status, method_payment, seller_id, total) VALUES ('2026-12-29 10:05:00-03', 'COMPLETED', 'CREDIT_CARD', 3, 56.70);
INSERT INTO tb_sale (moment, status, method_payment, seller_id, total, canceled_at) VALUES ('2026-12-29 13:30:00-03', 'CANCELED', 'PIX', 4, 14.95, '2026-12-29 13:50:00-03');
INSERT INTO tb_sale (moment, status, method_payment, seller_id, total) VALUES ('2026-12-30 09:50:00-03', 'COMPLETED', 'DEBIT_CARD', 5, 36.96);
INSERT INTO tb_sale (moment, status, method_payment, seller_id, total) VALUES ('2026-12-30 17:25:00-03', 'COMPLETED', 'PIX', 3, 77.00);

INSERT INTO tb_sale_item (sale_id, product_id, quantity, unit_price) VALUES (1, 1, 2, 10.00);
INSERT INTO tb_sale_item (sale_id, product_id, quantity, unit_price) VALUES (1, 3, 1, 28.90);
INSERT INTO tb_sale_item (sale_id, product_id, quantity, unit_price) VALUES (2, 5, 3, 2.99);
INSERT INTO tb_sale_item (sale_id, product_id, quantity, unit_price) VALUES (2, 6, 1, 12.50);
INSERT INTO tb_sale_item (sale_id, product_id, quantity, unit_price) VALUES (3, 4, 2, 8.90);
INSERT INTO tb_sale_item (sale_id, product_id, quantity, unit_price) VALUES (4, 3, 2, 28.90);
INSERT INTO tb_sale_item (sale_id, product_id, quantity, unit_price) VALUES (4, 4, 3, 8.90);
INSERT INTO tb_sale_item (sale_id, product_id, quantity, unit_price) VALUES (5, 7, 4, 3.50);
INSERT INTO tb_sale_item (sale_id, product_id, quantity, unit_price) VALUES (5, 8, 2, 5.00);
INSERT INTO tb_sale_item (sale_id, product_id, quantity, unit_price) VALUES (6, 2, 3, 8.50);
INSERT INTO tb_sale_item (sale_id, product_id, quantity, unit_price) VALUES (7, 3, 1, 28.90);
INSERT INTO tb_sale_item (sale_id, product_id, quantity, unit_price) VALUES (7, 4, 2, 8.90);
INSERT INTO tb_sale_item (sale_id, product_id, quantity, unit_price) VALUES (7, 1, 1, 10.00);
INSERT INTO tb_sale_item (sale_id, product_id, quantity, unit_price) VALUES (8, 5, 5, 2.99);
INSERT INTO tb_sale_item (sale_id, product_id, quantity, unit_price) VALUES (9, 6, 2, 12.50);
INSERT INTO tb_sale_item (sale_id, product_id, quantity, unit_price) VALUES (9, 5, 4, 2.99);
INSERT INTO tb_sale_item (sale_id, product_id, quantity, unit_price) VALUES (10, 1, 6, 10.00);
INSERT INTO tb_sale_item (sale_id, product_id, quantity, unit_price) VALUES (10, 2, 2, 8.50);
