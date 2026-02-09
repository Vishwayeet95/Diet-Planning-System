-- Create the database if it doesn't exist
CREATE DATABASE IF NOT EXISTS recipedb;
USE recipedb;

-- Create User table
CREATE TABLE IF NOT EXISTS user (
    user_id INT AUTO_INCREMENT PRIMARY KEY,
    fname VARCHAR(50) NOT NULL,
    lname VARCHAR(50) NOT NULL,
    password VARCHAR(50) NOT NULL,
    allergies TEXT,
    vegetarian BOOLEAN DEFAULT FALSE
);

-- Create Recipe table
CREATE TABLE IF NOT EXISTS recipe (
    recipe_id INT AUTO_INCREMENT PRIMARY KEY,
    recipe_name VARCHAR(100) NOT NULL,
    date_created DATE NOT NULL,
    instruction TEXT,
    prep_time INT
);

-- Create Ingredient table
CREATE TABLE IF NOT EXISTS ingredient (
    ingredient_id INT AUTO_INCREMENT PRIMARY KEY,
    ingredient_name VARCHAR(100) NOT NULL,
    quantity_in_stock DECIMAL(10,2) NOT NULL,
    measurement VARCHAR(20) NOT NULL,
    calorie_count INT NOT NULL
);

-- Create Meal table
CREATE TABLE IF NOT EXISTS meal (
    meal_id INT AUTO_INCREMENT PRIMARY KEY,
    calorie_count INT NOT NULL,
    num_servings INT NOT NULL
);

-- Insert sample recipes
INSERT INTO recipe (recipe_name, date_created, instruction, prep_time) VALUES
('Vegetable Stir Fry', '2024-03-20', '1. Heat oil in a pan\n2. Add vegetables\n3. Stir fry for 5 minutes\n4. Add sauce and serve', 15),
('Chicken Pasta', '2024-03-20', '1. Boil pasta\n2. Cook chicken\n3. Mix with sauce\n4. Add vegetables', 30),
('Fruit Smoothie', '2024-03-20', '1. Add fruits to blender\n2. Add yogurt\n3. Blend until smooth', 5);

-- Insert sample ingredients
INSERT INTO ingredient (ingredient_name, quantity_in_stock, measurement, calorie_count) VALUES
('Carrot', 10.5, 'kg', 41),
('Chicken Breast', 5.0, 'kg', 165),
('Pasta', 8.0, 'kg', 131),
('Banana', 12.0, 'pieces', 105),
('Yogurt', 3.0, 'liters', 59),
('Bell Pepper', 6.0, 'pieces', 30),
('Broccoli', 4.0, 'kg', 34);

-- Insert sample meals
INSERT INTO meal (calorie_count, num_servings) VALUES
(450, 2),
(600, 1),
(250, 1); 