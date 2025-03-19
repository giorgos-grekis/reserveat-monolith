-- This file allow to write SQL commands that will be emitted in test and dev.
-- The commands are commented as their support depends of the database
-- insert into myentity (id, field) values(1, 'field-1');
-- insert into myentity (id, field) values(2, 'field-2');
-- insert into myentity (id, field) values(3, 'field-3');
-- alter sequence myentity_seq restart with 4;0

-- DELETE EXISTING DATA
DELETE FROM reservations;
DELETE FROM reviews;
DELETE FROM peak_zones;
DELETE FROM schedules;
DELETE FROM tables;
DELETE FROM restaurants;
DELETE FROM users;

-- INSERT INTO ADDRESS TABLE
INSERT INTO address (street, number, city, postal_code, country)
VALUES ('Papagou', '90', 'Athens', '15772', 'Greece');

-- Assuming the ID is auto-generated, retrieve the last inserted address ID
SET @address_id = LAST_INSERT_ID();

-- INSERT INTO RESTAURANTS TABLE
INSERT INTO restaurant (name, cuisine, address_id, phone)
VALUES ('mike-restaurant', 'greek-cyprus-cuisine', @address_id, '2102384661'),
       ('george-restaurant', 'italian-cuisine', @address_id, '2102384662');

-- Retrieve restaurant IDs
SET @restaurant1_id = (SELECT id FROM restaurant WHERE name = 'mike-restaurant');
SET @restaurant2_id = (SELECT id FROM restaurant WHERE name = 'george-restaurant');

-- INSERT INTO SCHEDULES TABLE
INSERT INTO general_schedule (day, open_time, close_time, restaurant_id)
VALUES ('MONDAY', '12:00:00', '20:30:00', @restaurant1_id),
       ('SUNDAY', '12:00:00', '22:30:00', @restaurant2_id);

INSERT INTO special_schedule (date, open_time, close_time, restaurant_id)
VALUES ('12-25', '09:00:00', '16:00:00', @restaurant1_id);

-- INSERT INTO PEAK ZONES
INSERT INTO peak_zone (season, day, start_time, end_time, restaurant_id)
VALUES ('SUMMER', NULL, NULL, NULL, @restaurant1_id),
       (NULL, 'MONDAY', '12:00:00', '16:00:00', @restaurant1_id);

-- INSERT USERS
INSERT INTO users (username, password, first_name, last_name, email, role)
VALUES ('thanos23', '123456789', 'Thanos', 'Thanos', 'thanos32@gmail.com', 'OWNER'),
       ('thanos24', '232323239', 'Thanos', 'Thanos', 'george1@gmail.com', 'OWNER'),
       ('thano12', '34895266988', 'Thanos', 'Georgakopoulos', 'thanos2312@gmail.com', 'OWNER'),
       ('ioanna', 'alex4335', 'Ioanna', 'Alexopoulou', 'ioanna@gmail.com', 'OWNER'),
       ('admin', 'admin4556', 'Admin', 'Admin', 'admin14@gmail.com', 'FLOOR_MANAGER'),
       ('George12', 'george231299', 'Thanos', 'Korinos', 'ggeorgakopoulos.56@gmail.com', 'CUSTOMER'),
       ('Kostas1', '1tugiktorpe', 'Kostas', 'Papadopoulos', 'kostaspap1@gmail.com', 'CUSTOMER');

-- Retrieve user IDs
SET @owner_id = (SELECT id FROM users WHERE username = 'thanos23');
SET @manager_id = (SELECT id FROM users WHERE username = 'admin');
SET @customer_id = (SELECT id FROM users WHERE username = 'George12');
SET @customer2_id = (SELECT id FROM users WHERE username = 'Kostas1');

-- UPDATE RESTAURANT OWNER & MANAGER
UPDATE restaurant SET owner_id = @owner_id WHERE id = @restaurant1_id;
UPDATE restaurant SET owner_id = @owner_id WHERE id = @restaurant2_id;
UPDATE restaurant SET manager_id = @manager_id WHERE id = @restaurant1_id;

-- INSERT TELEPHONE NUMBER
INSERT INTO telephone_number (number, country_code, user_id)
VALUES ('99112233', 'CY', @customer_id);

-- INSERT REVIEW
INSERT INTO reviews (content, rating, customer_id)
VALUES ('The food was good', 'VERY_GOOD', @customer2_id);

-- INSERT TABLE
INSERT INTO tables (table_number, capacity, restaurant_id)
VALUES (1, 4, @restaurant1_id);

