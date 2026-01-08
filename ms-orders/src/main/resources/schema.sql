DROP TABLE IF EXISTS order_items;
DROP TABLE IF EXISTS orders;

CREATE TABLE orders
(
    id    BIGINT AUTO_INCREMENT PRIMARY KEY,
    total DECIMAL(10, 2)
);

CREATE TABLE order_items
(
    id         BIGINT AUTO_INCREMENT PRIMARY KEY,
    order_id   BIGINT,
    product_id BIGINT,
    quantity   INT,
    subtotal   DECIMAL(10, 2),
    FOREIGN KEY (order_id) REFERENCES orders (id)
);