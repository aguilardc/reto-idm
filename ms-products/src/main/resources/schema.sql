-- 1. Eliminar tabla si existe (opcional, útil para reinicios limpios en dev)
DROP TABLE IF EXISTS product;

-- 2. Crear la tabla
CREATE TABLE products (
                          id BIGINT AUTO_INCREMENT PRIMARY KEY,
                          name VARCHAR(255),
                          price DECIMAL(10, 2),
                          stock INT
);

-- 3. Insertar datos de prueba (Seeding)
INSERT INTO products (name, price, stock) VALUES ('Laptop Gamer HP', 2500.00, 10);
INSERT INTO products (name, price, stock) VALUES ('Mouse Logitech', 25.50, 50);
INSERT INTO products (name, price, stock) VALUES ('Teclado Mecánico', 120.00, 30);
INSERT INTO products (name, price, stock) VALUES ('Monitor Samsung 24"', 450.00, 15);
INSERT INTO products (name, price, stock) VALUES ('Silla Ergonómica', 350.00, 5);