-- Insert root category: Catalog
INSERT INTO categories (name, description, slug, parent_id, sort_order, is_active, created_at, updated_at) 
VALUES ('Catalog', 'Main product catalog', 'catalog', NULL, 1, true, NOW(), NOW());

-- Insert Men's Clothing as child of Catalog
INSERT INTO categories (name, description, slug, parent_id, sort_order, is_active, created_at, updated_at) 
VALUES ('Men''s Clothing', 'Clothing items for men', 'mens-clothing', 1, 1, true, NOW(), NOW());

-- Insert Men's Clothing subcategories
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