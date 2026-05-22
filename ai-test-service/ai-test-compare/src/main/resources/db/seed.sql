-- ============================================================
-- Seed data for price_compare
-- ============================================================

-- Test anonymous user
INSERT INTO anonymous_user (user_token) VALUES
('test-user-token-123');

-- 3C products seed data
INSERT INTO product (name, platform, price, spec_json, url, image_url) VALUES

-- iPhone 16 Pro Max 256G - all 3 platforms
('iPhone 16 Pro Max', 'jd',     9499.00, '{"storage":"256G","color":"black titanium"}', 'https://item.jd.com/iphone16promax256.html',    'https://img.example.com/iphone16pm-black.jpg'),
('iPhone 16 Pro Max', 'taobao', 9399.00, '{"storage":"256G","color":"black titanium"}', 'https://item.taobao.com/iphone16promax256.html','https://img.example.com/iphone16pm-black.jpg'),
('iPhone 16 Pro Max', 'pdd',    9299.00, '{"storage":"256G","color":"black titanium"}', 'https://mobile.pinduoduo.com/iphone16pm256.html','https://img.example.com/iphone16pm-black.jpg'),

-- iPhone 16 Pro Max 512G - 2 platforms
('iPhone 16 Pro Max', 'jd',     10999.00, '{"storage":"512G","color":"white titanium"}', 'https://item.jd.com/iphone16promax512.html',    'https://img.example.com/iphone16pm-white.jpg'),
('iPhone 16 Pro Max', 'taobao', 10799.00, '{"storage":"512G","color":"white titanium"}', 'https://item.taobao.com/iphone16promax512.html','https://img.example.com/iphone16pm-white.jpg'),

-- Huawei Mate 70 Pro - 2 platforms
('Huawei Mate 70 Pro', 'jd',     6999.00, '{"storage":"512G","color":"black"}', 'https://item.jd.com/huaweimate70pro.html',    'https://img.example.com/mate70pro-black.jpg'),
('Huawei Mate 70 Pro', 'taobao', 6899.00, '{"storage":"512G","color":"black"}', 'https://item.taobao.com/huaweimate70pro.html','https://img.example.com/mate70pro-black.jpg'),

-- Xiaomi 15 Ultra - 2 platforms
('Xiaomi 15 Ultra', 'jd',  6499.00, '{"storage":"512G","color":"white"}', 'https://item.jd.com/xiaomi15ultra.html',    'https://img.example.com/xiaomi15ultra-white.jpg'),
('Xiaomi 15 Ultra', 'pdd', 6399.00, '{"storage":"512G","color":"white"}', 'https://mobile.pinduoduo.com/xiaomi15ultra.html','https://img.example.com/xiaomi15ultra-white.jpg'),

-- Samsung Galaxy S25 Ultra - 1 platform
('Samsung Galaxy S25 Ultra', 'jd', 9999.00, '{"storage":"512G","color":"black"}', 'https://item.jd.com/samsungs25ultra.html', 'https://img.example.com/samsungs25ultra.jpg');
