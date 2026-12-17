-- Users
INSERT INTO tb_user (name, email, phone, birth_date, password, role)
VALUES ('Alice Johnson', 'alice.johnson@example.com', '11999990001', '1990-03-15',
        '$2a$10$5JYmwLFFfwehfh4bKjH1Yehrn1Gx4DQLxvhB1LatG4KlajUH2Kzh6', 'ADMIN'),
       ('John Carter', 'john.carter@example.com', '11999990002', '1995-07-22',
        '$2a$10$5JYmwLFFfwehfh4bKjH1Yehrn1Gx4DQLxvhB1LatG4KlajUH2Kzh6', 'SELLER'),
       ('Mary Thompson', 'mary.thompson@example.com', '11999990003', '1998-11-05',
        '$2a$10$5JYmwLFFfwehfh4bKjH1Yehrn1Gx4DQLxvhB1LatG4KlajUH2Kzh6', 'SELLER');

-- Categories
INSERT INTO tb_category (name)
VALUES ('Beverages'),
       ('Bakery'),
       ('Dairy'),
       ('Snacks'),
       ('Cleaning'),
       ('Personal Care');

-- Products
INSERT INTO tb_product (name, description, price, barcode, stock_quantity)
VALUES ('Water 500ml', 'Still mineral water', 1.99, '7890000000001', 150),
       ('Orange Juice 1L', 'Orange juice', 7.90, '7890000000002', 40),
       ('Cola 2L', 'Cola soft drink', 8.99, '7890000000003', 60),
       ('Coffee 500g', 'Ground coffee', 18.90, '7890000000004', 35),
       ('Green Tea', 'Box with 20 tea bags', 6.50, '7890000000005', 25),
       ('French Bread', 'Per unit', 0.80, '7890000000006', 200),
       ('Sliced Bread 500g', 'White sliced bread', 6.99, '7890000000007', 30),
       ('Croissant', 'Butter croissant', 3.50, '7890000000008', 40),
       ('Chocolate Cake', 'Slice of chocolate cake', 7.50, '7890000000009', 15),
       ('Milk 1L', 'Whole milk', 4.79, '7890000000010', 80),
       ('Butter 200g', 'Salted butter', 9.90, '7890000000011', 30),
       ('Cheese 200g', 'Sliced mozzarella', 10.90, '7890000000012', 25),
       ('Yogurt 170g', 'Plain yogurt', 2.99, '7890000000013', 50),
       ('Eggs', 'Dozen white eggs', 11.50, '7890000000014', 45),
       ('Potato Chips 100g', 'Salted chips', 5.99, '7890000000015', 70),
       ('Chocolate Bar 90g', 'Milk chocolate', 4.99, '7890000000016', 90),
       ('Cookies 140g', 'Chocolate chip cookies', 3.79, '7890000000017', 60),
       ('Popcorn 100g', 'Microwave popcorn', 3.49, '7890000000018', 40),
       ('Dish Soap 500ml', 'Dishwashing liquid', 2.49, '7890000000019', 65),
       ('Bleach 1L', 'Household bleach', 3.99, '7890000000020', 35),
       ('Sponges', 'Pack with 3 kitchen sponges', 4.50, '7890000000021', 50),
       ('Laundry Soap 1kg', 'Powder laundry soap', 15.90, '7890000000022', 20),
       ('Shampoo 350ml', 'For all hair types', 12.90, '7890000000023', 20),
       ('Toothpaste 90g', 'Fluoride toothpaste', 3.99, '7890000000024', 0),
       ('Bar Soap 90g', 'Moisturizing soap', 1.99, '7890000000025', 100);

-- Product x Category
INSERT INTO tb_product_category (product_id, category_id)
VALUES (1, 1),
       (2, 1),
       (3, 1),
       (4, 1),
       (5, 1),
       (6, 2),
       (7, 2),
       (8, 2),
       (9, 2),
       (9, 4),
       (10, 1),
       (10, 3),
       (11, 3),
       (12, 3),
       (13, 3),
       (13, 4),
       (14, 3),
       (15, 4),
       (16, 4),
       (17, 2),
       (17, 4),
       (18, 4),
       (19, 5),
       (20, 5),
       (21, 5),
       (22, 5),
       (23, 6),
       (24, 6),
       (25, 6);

-- Sales
INSERT INTO tb_sale (seller_id, moment, payment_method, status, total_value)
VALUES (3, '2026-12-03 08:30:00-03', 'PIX', 'COMPLETED', 38.98),
       (2, '2026-12-05 16:10:00-03', 'CASH', 'COMPLETED', 22.71),
       (1, '2026-12-07 12:45:00-03', 'DEBIT_CARD', 'COMPLETED', 30.87),
       (3, '2026-12-09 19:25:00-03', 'CREDIT_CARD', 'COMPLETED', 35.38),
       (2, '2026-12-11 09:15:00-03', 'PIX', 'COMPLETED', 24.79),
       (3, '2026-12-12 14:40:00-03', 'CASH', 'COMPLETED', 21.36),
       (2, '2026-12-14 18:05:00-03', 'CREDIT_CARD', 'COMPLETED', 21.87),
       (3, '2026-12-15 11:20:00-03', 'DEBIT_CARD', 'CANCELED', 23.97),
       (1, '2026-12-16 10:00:00-03', 'PIX', 'COMPLETED', 15.88),
       (2, '2026-12-17 10:50:00-03', 'PIX', 'COMPLETED', 29.40);

-- Sale Items
INSERT INTO tb_sale_item (sale_id, product_id, quantity, unit_price)
VALUES (1, 4, 1, 18.90),
       (1, 10, 2, 4.79),
       (1, 8, 3, 3.50),

       (2, 1, 6, 1.99),
       (2, 18, 2, 3.49),
       (2, 17, 1, 3.79),

       (3, 22, 1, 15.90),
       (3, 21, 2, 4.50),
       (3, 25, 3, 1.99),

       (4, 14, 1, 11.50),
       (4, 11, 1, 9.90),
       (4, 7, 2, 6.99),

       (5, 2, 2, 7.90),
       (5, 16, 1, 4.99),
       (5, 6, 5, 0.80),

       (6, 10, 3, 4.79),
       (6, 7, 1, 6.99),

       (7, 23, 1, 12.90),
       (7, 19, 2, 2.49),
       (7, 20, 1, 3.99),

       (8, 3, 2, 8.99),
       (8, 15, 1, 5.99),

       (9, 12, 1, 9.90),
       (9, 13, 2, 2.99),

       (10, 5, 1, 6.50),
       (10, 9, 2, 7.50),
       (10, 2, 1, 7.90);