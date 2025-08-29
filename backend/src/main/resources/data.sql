-- Insert root categories
INSERT INTO categories (name, description, slug, parent_id, sort_order, is_active, created_at, updated_at) VALUES
('Catalog', 'Main product catalog', 'catalog', NULL, 1, true, NOW(), NOW()),
('Mockups', 'Product mockups and templates', 'mockups', NULL, 2, true, NOW(), NOW());

-- Insert Men's Clothing under both Catalog and Mockups
INSERT INTO categories (name, description, slug, parent_id, sort_order, is_active, created_at, updated_at) VALUES
('Men''s Clothing', 'Clothing items for men', 'mens-clothing', 1, 1, true, NOW(), NOW()),
('Men''s Clothing', 'Men''s clothing mockups and templates', 'mockups-mens-clothing', 3, 1, true, NOW(), NOW());

-- Insert Men's Clothing subcategories under Catalog
INSERT INTO categories (name, description, slug, parent_id, sort_order, is_active, created_at, updated_at) VALUES
('T-shirts', 'Men''s t-shirts and casual tops', 't-shirts', 2, 1, true, NOW(), NOW()),
('Hoodies', 'Men''s hoodies and hooded sweatshirts', 'hoodies', 2, 2, true, NOW(), NOW()),
('Sweatshirts', 'Men''s sweatshirts and pullovers', 'sweatshirts', 2, 3, true, NOW(), NOW()),
('Long sleeves', 'Men''s long sleeve shirts', 'long-sleeves', 2, 4, true, NOW(), NOW()),
('Tank tops', 'Men''s tank tops and sleeveless shirts', 'tank-tops', 2, 5, true, NOW(), NOW()),
('Sportswear', 'Men''s athletic and sports clothing', 'sportswear', 2, 6, true, NOW(), NOW()),
('Bottoms', 'Men''s pants, shorts, and bottom wear', 'bottoms', 2, 7, true, NOW(), NOW()),
('Swimwear', 'Men''s swimwear and beach clothing', 'swimwear', 2, 8, true, NOW(), NOW()),
('Shoes', 'Men''s footwear and shoes', 'shoes', 2, 9, true, NOW(), NOW());

-- Insert Men's Clothing subcategories under Mockups
INSERT INTO categories (name, description, slug, parent_id, sort_order, is_active, created_at, updated_at) VALUES
('T-shirts', 'Men''s t-shirt mockups and templates', 'mockups-t-shirts', 4, 1, true, NOW(), NOW()),
('Hoodies', 'Men''s hoodie mockups and templates', 'mockups-hoodies', 4, 2, true, NOW(), NOW()),
('Sweatshirts', 'Men''s sweatshirt mockups and templates', 'mockups-sweatshirts', 4, 3, true, NOW(), NOW()),
('Long sleeves', 'Men''s long sleeve mockups and templates', 'mockups-long-sleeves', 4, 4, true, NOW(), NOW()),
('Tank tops', 'Men''s tank top mockups and templates', 'mockups-tank-tops', 4, 5, true, NOW(), NOW()),
('Sportswear', 'Men''s sportswear mockups and templates', 'mockups-sportswear', 4, 6, true, NOW(), NOW()),
('Bottoms', 'Men''s bottom wear mockups and templates', 'mockups-bottoms', 4, 7, true, NOW(), NOW()),
('Swimwear', 'Men''s swimwear mockups and templates', 'mockups-swimwear', 4, 8, true, NOW(), NOW()),
('Shoes', 'Men''s shoe mockups and templates', 'mockups-shoes', 4, 9, true, NOW(), NOW());