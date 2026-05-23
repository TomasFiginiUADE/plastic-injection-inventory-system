CREATE DATABASE inventory_system;

USE inventory_system;

CREATE TABLE products (
                          id INT PRIMARY KEY AUTO_INCREMENT,
                          name VARCHAR(100) NOT NULL,
                          size_mm INT NOT NULL,
                          type VARCHAR(50) NOT NULL,
                          units_per_bag INT NOT NULL,
                          stock_bags INT NOT NULL,
                          price_ars DECIMAL(10,2) NOT NULL
);

INSERT INTO products
(name, size_mm, type, units_per_bag, stock_bags, price_ars)
VALUES

    ('Tarugo 6mm Sin Tope', 6, 'Sin Tope', 2000, 120, 28500.00),

    ('Tarugo 6mm Con Tope', 6, 'Con Tope', 1500, 95, 31000.00),

    ('Tarugo 8mm Sin Tope', 8, 'Sin Tope', 1000, 80, 29500.00),

    ('Tarugo 8mm Con Tope', 8, 'Con Tope', 750, 60, 31800.00),

    ('Tarugo 10mm Sin Tope', 10, 'Sin Tope', 500, 45, 28700.00),

    ('Tarugo 10mm Con Tope', 10, 'Con Tope', 400, 40, 30100.00),

    ('Tarugo 12mm', 12, 'Sin Tope', 250, 25, 32500.00);