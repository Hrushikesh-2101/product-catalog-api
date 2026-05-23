-- Run this in PostgreSQL (pgAdmin / DBeaver) against database: postgres
-- Clears existing products and inserts 30 sample rows

TRUNCATE TABLE products RESTART IDENTITY;

INSERT INTO products (name, sku, description, price, category, created_at, updated_at) VALUES
('Wireless Mouse', 'SKU-ELEC-001', 'Ergonomic wireless mouse', 29.99, 'Electronics', NOW(), NOW()),
('Mechanical Keyboard', 'SKU-ELEC-002', 'RGB mechanical keyboard', 89.99, 'Electronics', NOW(), NOW()),
('USB-C Hub', 'SKU-ELEC-003', '7-in-1 USB-C adapter', 45.50, 'Electronics', NOW(), NOW()),
('27-inch Monitor', 'SKU-ELEC-004', '4K IPS display', 349.99, 'Electronics', NOW(), NOW()),
('Bluetooth Headphones', 'SKU-ELEC-005', 'Noise cancelling over-ear', 199.00, 'Electronics', NOW(), NOW()),
('Laptop Stand', 'SKU-ELEC-006', 'Aluminum adjustable stand', 39.99, 'Electronics', NOW(), NOW()),
('Webcam HD', 'SKU-ELEC-007', '1080p conference webcam', 59.99, 'Electronics', NOW(), NOW()),
('External SSD 1TB', 'SKU-ELEC-008', 'Portable NVMe SSD', 129.99, 'Electronics', NOW(), NOW()),
('Coffee Maker', 'SKU-HOME-001', '12-cup drip coffee maker', 49.99, 'Home', NOW(), NOW()),
('Air Fryer', 'SKU-HOME-002', '5.8 quart digital air fryer', 79.99, 'Home', NOW(), NOW()),
('Vacuum Cleaner', 'SKU-HOME-003', 'Cordless stick vacuum', 249.99, 'Home', NOW(), NOW()),
('Bed Sheet Set', 'SKU-HOME-004', 'Queen cotton sheet set', 59.99, 'Home', NOW(), NOW()),
('Desk Lamp', 'SKU-HOME-005', 'LED dimmable desk lamp', 34.99, 'Home', NOW(), NOW()),
('Running Shoes', 'SKU-SPORT-001', 'Lightweight running shoes', 119.99, 'Sports', NOW(), NOW()),
('Yoga Mat', 'SKU-SPORT-002', 'Non-slip exercise mat', 24.99, 'Sports', NOW(), NOW()),
('Dumbbell Set', 'SKU-SPORT-003', 'Adjustable 20kg set', 149.99, 'Sports', NOW(), NOW()),
('Tennis Racket', 'SKU-SPORT-004', 'Graphite tennis racket', 89.99, 'Sports', NOW(), NOW()),
('Water Bottle', 'SKU-SPORT-005', 'Insulated 1L bottle', 19.99, 'Sports', NOW(), NOW()),
('Java Programming', 'SKU-BOOK-001', 'Core Java fundamentals', 44.99, 'Books', NOW(), NOW()),
('Spring Boot in Action', 'SKU-BOOK-002', 'Spring Boot guide', 39.99, 'Books', NOW(), NOW()),
('Clean Code', 'SKU-BOOK-003', 'Software craftsmanship', 42.50, 'Books', NOW(), NOW()),
('Design Patterns', 'SKU-BOOK-004', 'Gang of Four patterns', 54.99, 'Books', NOW(), NOW()),
('Men Polo Shirt', 'SKU-CLOTH-001', 'Cotton polo shirt', 29.99, 'Clothing', NOW(), NOW()),
('Women Jeans', 'SKU-CLOTH-002', 'Slim fit denim jeans', 59.99, 'Clothing', NOW(), NOW()),
('Winter Jacket', 'SKU-CLOTH-003', 'Waterproof winter jacket', 129.99, 'Clothing', NOW(), NOW()),
('Running Shorts', 'SKU-CLOTH-004', 'Breathable athletic shorts', 34.99, 'Clothing', NOW(), NOW()),
('Leather Belt', 'SKU-CLOTH-005', 'Genuine leather belt', 24.99, 'Clothing', NOW(), NOW()),
('Gaming Laptop', 'SKU-ELEC-009', 'RTX gaming laptop 16GB RAM', 1299.99, 'Electronics', NOW(), NOW()),
('Smart Watch', 'SKU-ELEC-010', 'Fitness tracking smartwatch', 249.99, 'Electronics', NOW(), NOW()),
('Tablet 10 inch', 'SKU-ELEC-011', 'Android tablet 128GB', 299.99, 'Electronics', NOW(), NOW());
