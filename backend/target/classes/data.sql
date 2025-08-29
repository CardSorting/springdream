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

-- Insert Unisex Garment-Dyed T-shirt mockup product
INSERT INTO products (title, short_descriptor, brand, description, slug, category_id, price, sku, stock_quantity, sizes, colors, materials, image_url, is_active, is_mockup, created_at, updated_at) VALUES
('Unisex Garment-Dyed T-shirt', 'Crafted from high-quality, 100% US ring-spun cotton, the Comfort Colors 1717 tee offers a soft, medium-weight feel for lasting comfort. Its relaxed fit and classic crew neck make it a versatile choice for any occasion, from casual to semi-formal.', 'Comfort Colors® 1717', 'The fabric is pre-shrunk to ensure a consistent fit wash after wash. Each shirt is ethically made using US-grown cotton and features a signature sewn-in twill label.', 'unisex-garment-dyed-t-shirt', 13, 19.99, 'CC1717-MOCKUP', 999, 'S – 4XL', 'Available in multiple colors', '100% US ring-spun cotton', 'https://f005.backblazeb2.com/file/printeregg/mockups/t-shirt/Gemini_Generated_Image_23taq23taq23taq2.png', true, true, NOW(), NOW());

-- Insert product images for Unisex Garment-Dyed T-shirt
INSERT INTO product_images (image_url, alt_text, display_order, is_primary, product_id, created_at, updated_at) VALUES
('https://f005.backblazeb2.com/file/printeregg/mockups/t-shirt/Gemini_Generated_Image_23taq23taq23taq2.png', 'Unisex Garment-Dyed T-shirt Front View', 1, true, 1, NOW(), NOW()),
('https://f005.backblazeb2.com/file/printeregg/mockups/t-shirt/Gemini_Generated_Image_np116dnp116dnp11.png', 'Unisex Garment-Dyed T-shirt Side View', 2, false, 1, NOW(), NOW()),
('https://f005.backblazeb2.com/file/printeregg/mockups/t-shirt/Gemini_Generated_Image_ejx15jejx15jejx1.png', 'Unisex Garment-Dyed T-shirt Back View', 3, false, 1, NOW(), NOW()),
('https://f005.backblazeb2.com/file/printeregg/mockups/t-shirt/Gemini_Generated_Image_h97y1eh97y1eh97y.png', 'Unisex Garment-Dyed T-shirt Detail View', 4, false, 1, NOW(), NOW());