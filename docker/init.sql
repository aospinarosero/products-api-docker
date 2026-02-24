-- ============================================
-- Script de inicialización de Base de Datos
-- Products API - Actividad Docker
-- Arquitectura Hexagonal con Spring Boot
-- ============================================

-- Usar la base de datos
USE products_db;

-- ============================================
-- TABLA 1: categories (7 columnas)
-- Tipos: BIGINT, VARCHAR, TEXT, BOOLEAN, INT, VARCHAR, DATETIME
-- ============================================
CREATE TABLE IF NOT EXISTS categories (
    id              BIGINT          NOT NULL AUTO_INCREMENT,
    name            VARCHAR(100)    NOT NULL,
    description     TEXT            NULL,
    active          BOOLEAN         NOT NULL DEFAULT TRUE,
    display_order   INT             NULL,
    icon_url        VARCHAR(255)    NULL,
    created_at      DATETIME        NOT NULL,
    PRIMARY KEY (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- ============================================
-- TABLA 2: products (11 columnas)
-- Tipos: BIGINT, VARCHAR, TEXT, DECIMAL, INT, BOOLEAN, DOUBLE, VARCHAR, DATE, DATETIME, DATETIME
-- FK: category_id -> categories(id)
-- ============================================
CREATE TABLE IF NOT EXISTS products (
    id              BIGINT          NOT NULL AUTO_INCREMENT,
    name            VARCHAR(150)    NOT NULL,
    description     TEXT            NULL,
    price           DECIMAL(10,2)   NOT NULL,
    stock           INT             NOT NULL DEFAULT 0,
    available       BOOLEAN         NOT NULL DEFAULT TRUE,
    rating          DOUBLE          NULL,
    image_url       VARCHAR(255)    NULL,
    release_date    DATE            NULL,
    created_at      DATETIME        NOT NULL,
    updated_at      DATETIME        NULL,
    category_id     BIGINT          NOT NULL,
    PRIMARY KEY (id),
    CONSTRAINT fk_product_category FOREIGN KEY (category_id)
        REFERENCES categories(id) ON DELETE RESTRICT ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Índices
CREATE INDEX idx_products_category ON products(category_id);
CREATE INDEX idx_categories_active ON categories(active);

-- ============================================
-- DATOS INICIALES: 5 categorías
-- ============================================
INSERT INTO categories (name, description, active, display_order, icon_url, created_at) VALUES
('Electrónica', 'Dispositivos electrónicos, computadoras, smartphones y accesorios tecnológicos', TRUE, 1, 'https://example.com/icons/electronics.png', NOW()),
('Hogar', 'Artículos para el hogar, muebles, decoración y electrodomésticos', TRUE, 2, 'https://example.com/icons/home.png', NOW()),
('Deportes', 'Equipamiento deportivo, ropa deportiva y accesorios para fitness', TRUE, 3, 'https://example.com/icons/sports.png', NOW()),
('Libros', 'Libros físicos, ebooks, revistas y material educativo', TRUE, 4, 'https://example.com/icons/books.png', NOW()),
('Ropa', 'Vestimenta para hombres, mujeres y niños, calzado y accesorios', TRUE, 5, 'https://example.com/icons/clothing.png', NOW());

-- ============================================
-- DATOS INICIALES: 17 productos (más de 15)
-- ============================================
INSERT INTO products (name, description, price, stock, available, rating, image_url, release_date, category_id, created_at, updated_at) VALUES
-- Electrónica (5 productos)
('MacBook Pro 16 M3', 'Laptop profesional Apple con chip M3 Max, 36GB RAM, 1TB SSD', 3499.00, 25, TRUE, 4.9, 'https://example.com/macbook.jpg', '2024-01-15', 1, NOW(), NOW()),
('iPhone 15 Pro Max', 'Smartphone Apple con chip A17 Pro, 256GB, titanio azul', 1199.00, 50, TRUE, 4.8, 'https://example.com/iphone.jpg', '2024-02-01', 1, NOW(), NOW()),
('Samsung Galaxy S24', 'Smartphone Samsung con IA, 512GB, cámara 200MP', 1299.00, 35, TRUE, 4.7, 'https://example.com/galaxy.jpg', '2024-01-20', 1, NOW(), NOW()),
('Sony WH-1000XM5', 'Audífonos con cancelación de ruido, 30h batería', 399.00, 100, TRUE, 4.9, 'https://example.com/sony.jpg', '2023-06-10', 1, NOW(), NOW()),
('iPad Pro 12.9 M2', 'Tablet profesional con chip M2, 256GB', 1099.00, 40, TRUE, 4.8, 'https://example.com/ipad.jpg', '2023-10-15', 1, NOW(), NOW()),

-- Hogar (4 productos)
('Aspiradora Robot Roomba', 'Robot aspirador con mapeo y autovaciado', 599.00, 30, TRUE, 4.5, 'https://example.com/roomba.jpg', '2023-08-20', 2, NOW(), NOW()),
('Cafetera Nespresso', 'Máquina de café con espumador incluido', 249.00, 60, TRUE, 4.6, 'https://example.com/nespresso.jpg', '2023-05-01', 2, NOW(), NOW()),
('Smart TV LG OLED 65', 'Televisor OLED 4K con webOS y Dolby Vision', 1899.00, 15, TRUE, 4.8, 'https://example.com/lg-tv.jpg', '2024-01-10', 2, NOW(), NOW()),
('Licuadora Ninja', 'Licuadora profesional 1200W con vaso de vidrio', 159.00, 45, TRUE, 4.4, 'https://example.com/ninja.jpg', '2023-03-15', 2, NOW(), NOW()),

-- Deportes (3 productos)
('Bicicleta Trek MTB', 'Bicicleta de montaña con suspensión completa', 2499.00, 10, TRUE, 4.7, 'https://example.com/trek.jpg', '2023-09-15', 3, NOW(), NOW()),
('Cinta NordicTrack', 'Cinta de correr con pantalla HD 22 pulgadas', 1799.00, 8, TRUE, 4.4, 'https://example.com/treadmill.jpg', '2023-11-01', 3, NOW(), NOW()),
('Pesas Bowflex', 'Mancuernas ajustables 2-24kg cada una', 549.00, 45, TRUE, 4.6, 'https://example.com/bowflex.jpg', '2023-04-20', 3, NOW(), NOW()),

-- Libros (3 productos)
('Clean Code', 'Libro sobre código limpio por Robert Martin', 45.00, 200, TRUE, 4.9, 'https://example.com/cleancode.jpg', '2008-08-01', 4, NOW(), NOW()),
('Domain-Driven Design', 'DDD por Eric Evans - Diseño de software', 55.00, 150, TRUE, 4.8, 'https://example.com/ddd.jpg', '2003-08-30', 4, NOW(), NOW()),
('Pragmatic Programmer', 'Guía clásica para desarrolladores', 49.00, 180, TRUE, 4.7, 'https://example.com/pragmatic.jpg', '2019-09-13', 4, NOW(), NOW()),

-- Ropa (2 productos)
('Chaqueta North Face', 'Chaqueta Thermoball resistente al agua', 199.00, 75, TRUE, 4.5, 'https://example.com/northface.jpg', '2023-10-01', 5, NOW(), NOW()),
('Nike Air Max', 'Zapatillas deportivas con tecnología Air Max', 159.00, 120, TRUE, 4.6, 'https://example.com/airmax.jpg', '2024-01-05', 5, NOW(), NOW());

-- ============================================
-- Verificación
-- ============================================
SELECT 'Categorías:' AS info, COUNT(*) AS total FROM categories;
SELECT 'Productos:' AS info, COUNT(*) AS total FROM products;
