-- ============================================================
-- E-Commerce Database Seed Data
-- Run this AFTER Spring Boot has started at least once
-- (Spring Boot creates the tables via ddl-auto: update)
-- ============================================================

-- ============================================================
-- 1. USERS
-- Password for all users is: "password123"
-- BCrypt hash of "password123"
-- ============================================================
INSERT INTO users (first_name, last_name, email, password, phone, role, enabled, created_at, updated_at)
VALUES
  ('Admin',   'User',    'admin@example.com',   '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2uheWG/igi.', '9999999999', 'ADMIN',    true, NOW(), NOW()),
  ('John',    'Doe',     'john@example.com',    '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2uheWG/igi.', '1234567890', 'CUSTOMER', true, NOW(), NOW()),
  ('Jane',    'Smith',   'jane@example.com',    '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2uheWG/igi.', '9876543210', 'CUSTOMER', true, NOW(), NOW()),
  ('Bob',     'Johnson', 'bob@example.com',     '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2uheWG/igi.', '5551234567', 'CUSTOMER', true, NOW(), NOW()),
  ('Alice',   'Williams','alice@example.com',   '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2uheWG/igi.', '5559876543', 'CUSTOMER', true, NOW(), NOW());

-- ============================================================
-- 2. CARTS (one per user)
-- ============================================================
INSERT INTO carts (user_id, created_at, updated_at)
VALUES
  ((SELECT id FROM users WHERE email = 'admin@example.com'),  NOW(), NOW()),
  ((SELECT id FROM users WHERE email = 'john@example.com'),   NOW(), NOW()),
  ((SELECT id FROM users WHERE email = 'jane@example.com'),   NOW(), NOW()),
  ((SELECT id FROM users WHERE email = 'bob@example.com'),    NOW(), NOW()),
  ((SELECT id FROM users WHERE email = 'alice@example.com'),  NOW(), NOW());

-- ============================================================
-- 3. CATEGORIES
-- ============================================================
INSERT INTO categories (name, description, image_url, created_at, updated_at)
VALUES
  ('Electronics',     'Latest electronic gadgets and devices',          'https://images.unsplash.com/photo-1498049794561-7780e7231661?w=400', NOW(), NOW()),
  ('Clothing',        'Fashion, apparel and accessories',               'https://images.unsplash.com/photo-1523381210434-271e8be1f52b?w=400', NOW(), NOW()),
  ('Books',           'Books, novels and educational material',         'https://images.unsplash.com/photo-1544947950-fa07a98d237f?w=400', NOW(), NOW()),
  ('Home & Kitchen',  'Home appliances and kitchen essentials',         'https://images.unsplash.com/photo-1556909114-f6e7ad7d3136?w=400', NOW(), NOW()),
  ('Sports',          'Sports equipment and outdoor gear',              'https://images.unsplash.com/photo-1461896836934-ffe607ba8211?w=400', NOW(), NOW()),
  ('Beauty',          'Beauty and personal care products',              'https://images.unsplash.com/photo-1522335789203-aabd1fc54bc9?w=400', NOW(), NOW()),
  ('Toys',            'Toys and games for all ages',                    'https://images.unsplash.com/photo-1558060370-d644479cb6f7?w=400', NOW(), NOW()),
  ('Automotive',      'Car accessories and automotive products',        'https://images.unsplash.com/photo-1492144534655-ae79c964c9d7?w=400', NOW(), NOW());

-- ============================================================
-- 4. PRODUCTS
-- ============================================================
INSERT INTO products (name, description, price, sale_price, stock, image_url, sku, active, category_id, created_at, updated_at)
VALUES

-- Electronics
('iPhone 15 Pro',
 'Apple iPhone 15 Pro with A17 Pro chip, 48MP camera system, and titanium design. Features ProMotion display and USB-C connectivity.',
 999.99, 949.99, 50,
 'https://images.unsplash.com/photo-1592750475338-74b7b21085ab?w=500',
 'APL-IPH15PRO', true,
 (SELECT id FROM categories WHERE name = 'Electronics'), NOW(), NOW()),

('Samsung Galaxy S24 Ultra',
 'Samsung flagship with 200MP camera, S Pen, and Snapdragon 8 Gen 3 processor. The ultimate Android experience.',
 1199.99, 1099.99, 35,
 'https://images.unsplash.com/photo-1610945265064-0e34e5519bbf?w=500',
 'SAM-S24ULTRA', true,
 (SELECT id FROM categories WHERE name = 'Electronics'), NOW(), NOW()),

('MacBook Pro 14 M3',
 'Apple MacBook Pro 14-inch with M3 chip, 18-hour battery life, and Liquid Retina XDR display.',
 1999.99, NULL, 20,
 'https://images.unsplash.com/photo-1517336714731-489689fd1ca8?w=500',
 'APL-MBP14M3', true,
 (SELECT id FROM categories WHERE name = 'Electronics'), NOW(), NOW()),

('Sony WH-1000XM5 Headphones',
 'Industry-leading noise canceling headphones with 30-hour battery and multipoint connection.',
 399.99, 299.99, 75,
 'https://images.unsplash.com/photo-1505740420928-5e560c06d30e?w=500',
 'SNY-WH1000XM5', true,
 (SELECT id FROM categories WHERE name = 'Electronics'), NOW(), NOW()),

('iPad Pro 12.9',
 'Apple iPad Pro with M2 chip, Ultra Retina XDR display, and Apple Pencil support.',
 1099.99, 999.99, 30,
 'https://images.unsplash.com/photo-1544244015-0df4b3ffc6b0?w=500',
 'APL-IPADPRO129', true,
 (SELECT id FROM categories WHERE name = 'Electronics'), NOW(), NOW()),

('Dell XPS 15',
 'Dell XPS 15 with Intel Core i7, 16GB RAM, 512GB SSD, and OLED display.',
 1799.99, 1599.99, 15,
 'https://images.unsplash.com/photo-1593642632559-0c6d3fc62b89?w=500',
 'DEL-XPS15', true,
 (SELECT id FROM categories WHERE name = 'Electronics'), NOW(), NOW()),

('LG 4K OLED TV 55"',
 'LG 55-inch 4K OLED TV with Dolby Vision, AI ThinQ, and stunning contrast.',
 1499.99, 1299.99, 10,
 'https://images.unsplash.com/photo-1593359677879-a4bb92f829e1?w=500',
 'LG-OLED55', true,
 (SELECT id FROM categories WHERE name = 'Electronics'), NOW(), NOW()),

('Canon EOS R6 Mark II',
 'Full-frame mirrorless camera with 40fps shooting, 6K RAW video, and advanced AF.',
 2499.99, NULL, 12,
 'https://images.unsplash.com/photo-1516035069371-29a1b244cc32?w=500',
 'CAN-EOSR6MK2', true,
 (SELECT id FROM categories WHERE name = 'Electronics'), NOW(), NOW()),

-- Clothing
('Classic White T-Shirt',
 '100% premium cotton t-shirt. Comfortable, durable and perfect for everyday wear.',
 29.99, 19.99, 200,
 'https://images.unsplash.com/photo-1521572163474-6864f9cf17ab?w=500',
 'CLT-TSHIRT-WHT', true,
 (SELECT id FROM categories WHERE name = 'Clothing'), NOW(), NOW()),

('Slim Fit Jeans - Blue',
 'Classic slim fit denim jeans in mid-wash blue. Made from stretch denim for comfort.',
 79.99, 59.99, 150,
 'https://images.unsplash.com/photo-1542272454315-4c01d7abdf4a?w=500',
 'CLT-JEANS-BLU', true,
 (SELECT id FROM categories WHERE name = 'Clothing'), NOW(), NOW()),

('Running Sneakers',
 'Lightweight running shoes with responsive cushioning and breathable mesh upper.',
 129.99, 99.99, 80,
 'https://images.unsplash.com/photo-1542291026-7eec264c27ff?w=500',
 'CLT-SNKR-RUN', true,
 (SELECT id FROM categories WHERE name = 'Clothing'), NOW(), NOW()),

('Winter Puffer Jacket',
 'Warm puffer jacket with water-resistant exterior and cozy down fill. Perfect for cold weather.',
 199.99, 149.99, 60,
 'https://images.unsplash.com/photo-1539533018447-63fcce2678e3?w=500',
 'CLT-JACKET-PUF', true,
 (SELECT id FROM categories WHERE name = 'Clothing'), NOW(), NOW()),

-- Books
('Clean Code by Robert Martin',
 'A handbook of agile software craftsmanship. Learn to write clean, maintainable code.',
 49.99, 39.99, 100,
 'https://images.unsplash.com/photo-1532012197267-da84d127e765?w=500',
 'BK-CLEANCODE', true,
 (SELECT id FROM categories WHERE name = 'Books'), NOW(), NOW()),

('The Pragmatic Programmer',
 'Your journey to mastery. A timeless guide for software developers.',
 44.99, NULL, 85,
 'https://images.unsplash.com/photo-1497633762265-9d179a990aa6?w=500',
 'BK-PRAGPROG', true,
 (SELECT id FROM categories WHERE name = 'Books'), NOW(), NOW()),

('Spring Boot in Action',
 'Comprehensive guide to building modern Java applications with Spring Boot.',
 54.99, 44.99, 70,
 'https://images.unsplash.com/photo-1589998059171-988d887df646?w=500',
 'BK-SPRINGBOOT', true,
 (SELECT id FROM categories WHERE name = 'Books'), NOW(), NOW()),

-- Home & Kitchen
('Instant Pot Duo 7-in-1',
 '7-in-1 multi-use pressure cooker, slow cooker, rice cooker, steamer, saute, yogurt maker, warmer.',
 99.99, 79.99, 45,
 'https://images.unsplash.com/photo-1585515320310-259814833e62?w=500',
 'HK-INSTPOT7', true,
 (SELECT id FROM categories WHERE name = 'Home & Kitchen'), NOW(), NOW()),

('Dyson V15 Vacuum',
 'Dyson V15 cordless vacuum with laser dust detection and 60-minute battery life.',
 749.99, 649.99, 25,
 'https://images.unsplash.com/photo-1558317374-067fb5f30001?w=500',
 'HK-DYSONV15', true,
 (SELECT id FROM categories WHERE name = 'Home & Kitchen'), NOW(), NOW()),

('Nespresso Vertuo Coffee Maker',
 'Premium coffee machine with centrifusion technology for barista-quality coffee at home.',
 199.99, 159.99, 40,
 'https://images.unsplash.com/photo-1495474472287-4d71bcdd2085?w=500',
 'HK-NESPRESSO', true,
 (SELECT id FROM categories WHERE name = 'Home & Kitchen'), NOW(), NOW()),

-- Sports
('Yoga Mat Premium',
 'Extra thick 6mm non-slip yoga mat with alignment lines. Ideal for yoga, pilates and stretching.',
 49.99, 34.99, 120,
 'https://images.unsplash.com/photo-1601925228008-10eab80162e9?w=500',
 'SPT-YOGAMAT', true,
 (SELECT id FROM categories WHERE name = 'Sports'), NOW(), NOW()),

('Adjustable Dumbbell Set',
 'Space-saving adjustable dumbbells from 5 to 52.5 lbs. Replace 15 sets of weights.',
 349.99, 299.99, 30,
 'https://images.unsplash.com/photo-1517963879433-6ad2b056d712?w=500',
 'SPT-DUMBBELL', true,
 (SELECT id FROM categories WHERE name = 'Sports'), NOW(), NOW()),

('Mountain Bike Helmet',
 'Lightweight MIPS mountain bike helmet with 20 vents and adjustable fit system.',
 89.99, 69.99, 55,
 'https://images.unsplash.com/photo-1557803175-8cb69a99c53a?w=500',
 'SPT-HELMET', true,
 (SELECT id FROM categories WHERE name = 'Sports'), NOW(), NOW()),

-- Beauty
('The Ordinary Skincare Set',
 'Complete skincare routine set including hyaluronic acid serum, niacinamide and retinol.',
 59.99, 49.99, 90,
 'https://images.unsplash.com/photo-1596462502278-27bfdc403348?w=500',
 'BTY-SKINCARE', true,
 (SELECT id FROM categories WHERE name = 'Beauty'), NOW(), NOW()),

('Electric Face Cleanser',
 'Sonic facial cleansing brush with 3 modes and waterproof design for deep cleansing.',
 79.99, 59.99, 65,
 'https://images.unsplash.com/photo-1556228720-195a672e8a03?w=500',
 'BTY-CLEANSER', true,
 (SELECT id FROM categories WHERE name = 'Beauty'), NOW(), NOW());

-- ============================================================
-- 5. ADDRESSES
-- ============================================================
INSERT INTO addresses (user_id, full_name, street, city, state, zip_code, country, phone, is_default, created_at, updated_at)
VALUES
  ((SELECT id FROM users WHERE email = 'john@example.com'),
   'John Doe', '123 Main Street', 'New York', 'NY', '10001', 'USA', '1234567890', true, NOW(), NOW()),

  ((SELECT id FROM users WHERE email = 'john@example.com'),
   'John Doe', '456 Oak Avenue', 'Los Angeles', 'CA', '90001', 'USA', '1234567890', false, NOW(), NOW()),

  ((SELECT id FROM users WHERE email = 'jane@example.com'),
   'Jane Smith', '789 Pine Road', 'Chicago', 'IL', '60601', 'USA', '9876543210', true, NOW(), NOW()),

  ((SELECT id FROM users WHERE email = 'bob@example.com'),
   'Bob Johnson', '321 Elm Street', 'Houston', 'TX', '77001', 'USA', '5551234567', true, NOW(), NOW()),

  ((SELECT id FROM users WHERE email = 'alice@example.com'),
   'Alice Williams', '654 Maple Drive', 'Phoenix', 'AZ', '85001', 'USA', '5559876543', true, NOW(), NOW());

-- ============================================================
-- 6. REVIEWS
-- ============================================================
INSERT INTO reviews (product_id, user_id, rating, title, comment, created_at, updated_at)
VALUES
  ((SELECT id FROM products WHERE sku = 'APL-IPH15PRO'),
   (SELECT id FROM users WHERE email = 'john@example.com'),
   5, 'Absolutely Amazing!',
   'Best iPhone yet. The camera quality is incredible and the titanium design feels premium. Battery life is great too.',
   NOW(), NOW()),

  ((SELECT id FROM products WHERE sku = 'APL-IPH15PRO'),
   (SELECT id FROM users WHERE email = 'jane@example.com'),
   4, 'Great phone, pricey but worth it',
   'Really happy with this purchase. The A17 Pro chip makes everything buttery smooth. Only complaint is the price.',
   NOW(), NOW()),

  ((SELECT id FROM products WHERE sku = 'SAM-S24ULTRA'),
   (SELECT id FROM users WHERE email = 'bob@example.com'),
   5, 'Best Android phone I have ever used',
   'The S Pen is incredibly useful and the 200MP camera is mind blowing. Samsung has outdone themselves.',
   NOW(), NOW()),

  ((SELECT id FROM products WHERE sku = 'APL-MBP14M3'),
   (SELECT id FROM users WHERE email = 'alice@example.com'),
   5, 'Incredible machine',
   'The M3 chip is blazing fast. I can run multiple virtual machines, edit 4K video, and still have 15 hours of battery.',
   NOW(), NOW()),

  ((SELECT id FROM products WHERE sku = 'SNY-WH1000XM5'),
   (SELECT id FROM users WHERE email = 'john@example.com'),
   5, 'Best noise canceling headphones',
   'These headphones are absolutely incredible. The noise canceling is on another level. Perfect for travel and work.',
   NOW(), NOW()),

  ((SELECT id FROM products WHERE sku = 'CLT-TSHIRT-WHT'),
   (SELECT id FROM users WHERE email = 'jane@example.com'),
   4, 'Great quality t-shirt',
   'Super soft and comfortable. Washes well and doesnt shrink. Will definitely buy more colors.',
   NOW(), NOW()),

  ((SELECT id FROM products WHERE sku = 'CLT-JEANS-BLU'),
   (SELECT id FROM users WHERE email = 'bob@example.com'),
   4, 'Perfect fit',
   'Great slim fit jeans. The stretch denim makes them really comfortable for all day wear.',
   NOW(), NOW()),

  ((SELECT id FROM products WHERE sku = 'BK-CLEANCODE'),
   (SELECT id FROM users WHERE email = 'alice@example.com'),
   5, 'Must read for every developer',
   'This book completely changed how I write code. Every developer should read this at least once in their career.',
   NOW(), NOW()),

  ((SELECT id FROM products WHERE sku = 'HK-INSTPOT7'),
   (SELECT id FROM users WHERE email = 'john@example.com'),
   5, 'Best kitchen appliance ever',
   'I use this every single day. Makes cooking so much easier and faster. The pressure cooker function is amazing.',
   NOW(), NOW()),

  ((SELECT id FROM products WHERE sku = 'SPT-YOGAMAT'),
   (SELECT id FROM users WHERE email = 'jane@example.com'),
   5, 'Perfect yoga mat',
   'Great thickness and the non-slip surface is excellent. The alignment lines are super helpful for beginners.',
   NOW(), NOW());

-- ============================================================
-- 7. ORDERS with ORDER ITEMS
-- ============================================================

-- Order 1: John - Delivered
INSERT INTO orders (order_number, user_id, status, total_amount, shipping_amount, discount_amount,
                    shipping_address_id, payment_method, payment_status, notes, created_at, updated_at)
VALUES (
  'ORD-20240101120000-ABC123',
  (SELECT id FROM users WHERE email = 'john@example.com'),
  'DELIVERED', 1955.97, 5.99, 0.00,
  (SELECT id FROM addresses WHERE user_id = (SELECT id FROM users WHERE email = 'john@example.com') AND is_default = true),
  'CREDIT_CARD', 'PAID', 'Please leave at door',
  NOW() - INTERVAL '30 days', NOW() - INTERVAL '25 days'
);

INSERT INTO order_items (order_id, product_id, quantity, unit_price, total_price, created_at, updated_at)
VALUES
  ((SELECT id FROM orders WHERE order_number = 'ORD-20240101120000-ABC123'),
   (SELECT id FROM products WHERE sku = 'APL-IPH15PRO'), 1, 949.99, 949.99, NOW(), NOW()),
  ((SELECT id FROM orders WHERE order_number = 'ORD-20240101120000-ABC123'),
   (SELECT id FROM products WHERE sku = 'SNY-WH1000XM5'), 1, 299.99, 299.99, NOW(), NOW()),
  ((SELECT id FROM orders WHERE order_number = 'ORD-20240101120000-ABC123'),
   (SELECT id FROM products WHERE sku = 'CLT-TSHIRT-WHT'), 2, 19.99, 39.99, NOW(), NOW()),
  ((SELECT id FROM orders WHERE order_number = 'ORD-20240101120000-ABC123'),
   (SELECT id FROM products WHERE sku = 'BK-CLEANCODE'), 1, 39.99, 39.99, NOW(), NOW());

-- Order 2: Jane - Shipped
INSERT INTO orders (order_number, user_id, status, total_amount, shipping_amount, discount_amount,
                    shipping_address_id, payment_method, payment_status, notes, created_at, updated_at)
VALUES (
  'ORD-20240115090000-DEF456',
  (SELECT id FROM users WHERE email = 'jane@example.com'),
  'SHIPPED', 2005.97, 5.99, 0.00,
  (SELECT id FROM addresses WHERE user_id = (SELECT id FROM users WHERE email = 'jane@example.com') AND is_default = true),
  'PAYPAL', 'PAID', NULL,
  NOW() - INTERVAL '5 days', NOW() - INTERVAL '3 days'
);

INSERT INTO order_items (order_id, product_id, quantity, unit_price, total_price, created_at, updated_at)
VALUES
  ((SELECT id FROM orders WHERE order_number = 'ORD-20240115090000-DEF456'),
   (SELECT id FROM products WHERE sku = 'APL-MBP14M3'), 1, 1999.99, 1999.99, NOW(), NOW());

-- Order 3: Bob - Processing
INSERT INTO orders (order_number, user_id, status, total_amount, shipping_amount, discount_amount,
                    shipping_address_id, payment_method, payment_status, notes, created_at, updated_at)
VALUES (
  'ORD-20240120150000-GHI789',
  (SELECT id FROM users WHERE email = 'bob@example.com'),
  'PROCESSING', 1455.97, 5.99, 0.00,
  (SELECT id FROM addresses WHERE user_id = (SELECT id FROM users WHERE email = 'bob@example.com') AND is_default = true),
  'DEBIT_CARD', 'PAID', 'Gift wrapping please',
  NOW() - INTERVAL '2 days', NOW() - INTERVAL '1 day'
);

INSERT INTO order_items (order_id, product_id, quantity, unit_price, total_price, created_at, updated_at)
VALUES
  ((SELECT id FROM orders WHERE order_number = 'ORD-20240120150000-GHI789'),
   (SELECT id FROM products WHERE sku = 'SAM-S24ULTRA'), 1, 1099.99, 1099.99, NOW(), NOW()),
  ((SELECT id FROM orders WHERE order_number = 'ORD-20240120150000-GHI789'),
   (SELECT id FROM products WHERE sku = 'CLT-JEANS-BLU'), 2, 59.99, 119.99, NOW(), NOW()),
  ((SELECT id FROM orders WHERE order_number = 'ORD-20240120150000-GHI789'),
   (SELECT id FROM products WHERE sku = 'SPT-YOGAMAT'), 1, 34.99, 34.99, NOW(), NOW());

-- Order 4: Alice - Pending
INSERT INTO orders (order_number, user_id, status, total_amount, shipping_amount, discount_amount,
                    shipping_address_id, payment_method, payment_status, notes, created_at, updated_at)
VALUES (
  'ORD-20240122180000-JKL012',
  (SELECT id FROM users WHERE email = 'alice@example.com'),
  'PENDING', 985.97, 5.99, 0.00,
  (SELECT id FROM addresses WHERE user_id = (SELECT id FROM users WHERE email = 'alice@example.com') AND is_default = true),
  'CREDIT_CARD', 'PENDING', NULL,
  NOW(), NOW()
);

INSERT INTO order_items (order_id, product_id, quantity, unit_price, total_price, created_at, updated_at)
VALUES
  ((SELECT id FROM orders WHERE order_number = 'ORD-20240122180000-JKL012'),
   (SELECT id FROM products WHERE sku = 'APL-IPADPRO129'), 1, 999.99, 999.99, NOW(), NOW());

-- ============================================================
-- 8. CART ITEMS (active carts for john and jane)
-- ============================================================
INSERT INTO cart_items (cart_id, product_id, quantity, created_at, updated_at)
VALUES
  ((SELECT id FROM carts WHERE user_id = (SELECT id FROM users WHERE email = 'john@example.com')),
   (SELECT id FROM products WHERE sku = 'DEL-XPS15'), 1, NOW(), NOW()),

  ((SELECT id FROM carts WHERE user_id = (SELECT id FROM users WHERE email = 'john@example.com')),
   (SELECT id FROM products WHERE sku = 'BK-SPRINGBOOT'), 2, NOW(), NOW()),

  ((SELECT id FROM carts WHERE user_id = (SELECT id FROM users WHERE email = 'jane@example.com')),
   (SELECT id FROM products WHERE sku = 'BTY-SKINCARE'), 1, NOW(), NOW()),

  ((SELECT id FROM carts WHERE user_id = (SELECT id FROM users WHERE email = 'jane@example.com')),
   (SELECT id FROM products WHERE sku = 'HK-NESPRESSO'), 1, NOW(), NOW());

-- ============================================================
-- VERIFY DATA
-- ============================================================
SELECT 'Users'      AS table_name, COUNT(*) AS total FROM users
UNION ALL
SELECT 'Categories', COUNT(*) FROM categories
UNION ALL
SELECT 'Products',   COUNT(*) FROM products
UNION ALL
SELECT 'Orders',     COUNT(*) FROM orders
UNION ALL
SELECT 'Reviews',    COUNT(*) FROM reviews
UNION ALL
SELECT 'Addresses',  COUNT(*) FROM addresses
UNION ALL
SELECT 'Cart Items', COUNT(*) FROM cart_items;
