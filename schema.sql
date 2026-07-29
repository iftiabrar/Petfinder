--------------------------------------------------------------------------------
-- PetFinder - database schema
--------------------------------------------------------------------------------
-- YOU PROBABLY DO NOT NEED TO RUN THIS.
--
-- PetFinder creates these tables by itself the first time it starts (see
-- Class/Schema.java). This script is here for reference, and for the case where
-- you are on Oracle with an account that is not allowed to create tables - then
-- a DBA can run it for you.
--
-- The types below (VARCHAR, INT, DECIMAL) are accepted by both Oracle and H2,
-- so the same script works on either.
--
-- How to run it on Oracle:
--     sqlplus system/YOUR_PASSWORD@localhost:1521/xe @schema.sql
--------------------------------------------------------------------------------


--------------------------------------------------------------------------------
-- 1. user_info  - accounts created on the Sign up page
--    Read by  : Frame/Signin.java, Frame/UserData.java
--    Written  : Frame/Page1.java, Frame/UserData.java
--------------------------------------------------------------------------------
CREATE TABLE user_info (
    username    VARCHAR2(50)  PRIMARY KEY,
    password    VARCHAR2(100) NOT NULL,
    email       VARCHAR2(100),
    phone       VARCHAR2(20),
    gender      VARCHAR2(10),
    address     VARCHAR2(200)
);


--------------------------------------------------------------------------------
-- 2. admin  - accounts that can open the admin panel
--    Read by  : Frame/Admin.java
--------------------------------------------------------------------------------
CREATE TABLE admin (
    username    VARCHAR2(50)  PRIMARY KEY,
    password    VARCHAR2(100) NOT NULL
);

-- Starter admin account. CHANGE THIS PASSWORD before using the app for anything real.
INSERT INTO admin (username, password) VALUES ('admin', 'changeme');


--------------------------------------------------------------------------------
-- 3. PRODUCT_SALES  - shopping basket for the food / grooming / toys pages
--    Read + written by : Frame/food.java, Frame/grooming.java, Frame/toys.java
--
--    The application never inserts rows here - it only runs UPDATE statements
--    against fixed ITEM_NO values (1-18). All 18 rows must exist up front or the
--    Add / Remove buttons will appear to do nothing.
--
--    ITEM_NO 1-6   -> Pet food page
--    ITEM_NO 7-12  -> Grooming page
--    ITEM_NO 13-18 -> Pet toys page
--------------------------------------------------------------------------------
CREATE TABLE product_sales (
    item_no     NUMBER(3)     PRIMARY KEY,
    item_name   VARCHAR2(50),
    unit_price  NUMBER(10,2)  DEFAULT 0 NOT NULL,
    quantity    NUMBER(10)    DEFAULT 0 NOT NULL,
    total       NUMBER(12,2)  DEFAULT 0 NOT NULL
);

-- Pet food (prices match the labels on the Pet food page)
INSERT INTO product_sales (item_no, item_name, unit_price, quantity, total) VALUES ( 1, 'Cat Food',        800,  0, 0);
INSERT INTO product_sales (item_no, item_name, unit_price, quantity, total) VALUES ( 2, 'Dog Food',       1000,  0, 0);
INSERT INTO product_sales (item_no, item_name, unit_price, quantity, total) VALUES ( 3, 'Fish Food',       400,  0, 0);
INSERT INTO product_sales (item_no, item_name, unit_price, quantity, total) VALUES ( 4, 'Bird Food',       250,  0, 0);
INSERT INTO product_sales (item_no, item_name, unit_price, quantity, total) VALUES ( 5, 'Rabbit Food',     500,  0, 0);
INSERT INTO product_sales (item_no, item_name, unit_price, quantity, total) VALUES ( 6, 'Treat Food',     1300,  0, 0);

-- Grooming
INSERT INTO product_sales (item_no, item_name, unit_price, quantity, total) VALUES ( 7, 'Roller',          350,  0, 0);
INSERT INTO product_sales (item_no, item_name, unit_price, quantity, total) VALUES ( 8, 'Spray',           400,  0, 0);
INSERT INTO product_sales (item_no, item_name, unit_price, quantity, total) VALUES ( 9, 'Bath Tool',       800,  0, 0);
INSERT INTO product_sales (item_no, item_name, unit_price, quantity, total) VALUES (10, 'Shampoo',         500,  0, 0);
INSERT INTO product_sales (item_no, item_name, unit_price, quantity, total) VALUES (11, 'Nail Cutter Kit', 650,  0, 0);
INSERT INTO product_sales (item_no, item_name, unit_price, quantity, total) VALUES (12, 'Versatile Tool', 1200,  0, 0);

-- Pet toys
INSERT INTO product_sales (item_no, item_name, unit_price, quantity, total) VALUES (13, 'Dog Toy',         900,  0, 0);
INSERT INTO product_sales (item_no, item_name, unit_price, quantity, total) VALUES (14, 'Bird Ball',       100,  0, 0);
INSERT INTO product_sales (item_no, item_name, unit_price, quantity, total) VALUES (15, 'Bird Ring',       450,  0, 0);
INSERT INTO product_sales (item_no, item_name, unit_price, quantity, total) VALUES (16, 'Cat Toy',         300,  0, 0);
INSERT INTO product_sales (item_no, item_name, unit_price, quantity, total) VALUES (17, 'Rabbit Toy Set', 1200,  0, 0);
INSERT INTO product_sales (item_no, item_name, unit_price, quantity, total) VALUES (18, 'Dog Chew Toy',    500,  0, 0);

COMMIT;


--------------------------------------------------------------------------------
-- Useful during development
--------------------------------------------------------------------------------
-- Reset every basket back to empty:
--     UPDATE product_sales SET quantity = 0, total = 0;
--     COMMIT;
--
-- Start over completely:
--     DROP TABLE user_info;
--     DROP TABLE admin;
--     DROP TABLE product_sales;
--------------------------------------------------------------------------------
