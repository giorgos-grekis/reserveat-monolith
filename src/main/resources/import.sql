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


-- insert into RESTAURANTS TABLE
insert into restaurants (id, name, cuisine_type, phone_number)
values (1, 'mike-restaurant', 'greek-cyprus-cuisine', '2102384661'),
       (2, 'george-restaurant', 'italian-cuisine', '2102384662');

-- -- Retrieve restaurant IDs
SET @restaurant1_id = (select id from restaurants where name = 'mike-restaurant');
SET @restaurant2_id = (select id from restaurants where name = 'george-restaurant');

-- insert into SCHEDULES TABLE
insert into schedules (id, schedule_day, date, opening_time, closing_time, restaurant_id, type)
values (1, 'MONDAY',NULL, '12:00:00', '20:30:00', @restaurant1_id, 'GENERAL'),
       (2, 'SUNDAY',NULL, '12:00:00', '22:30:00', @restaurant2_id, 'GENERAL'),
       (3, NULL, '12-25', '09:00:00', '16:00:00', @restaurant1_id, 'SPECIAL');

-- insert into PEAK ZONES
insert into peak_zones (id, season, peak_day, time_from, time_to, restaurant_id)
values (1, 'SUMMER', NULL, NULL, NULL, @restaurant1_id),
       (2, NULL, 'MONDAY', '12:00:00', '16:00:00', @restaurant1_id);

-- CREATE A SUPER_USER
insert into users (username, password, first_name, last_name, email, user_type)
values ('superUser', 'superUser', 'superUser', 'superUser', 'superUser@gmail.com', 'OWNER');


-- INSERT USERS
insert into users (username, password, first_name, last_name, email, user_type)
values ('thanos23', '123456789', 'Thanos', 'Thanos', 'thanos32@gmail.com', 'OWNER'),
       ('thanos24', '232323239', 'Thanos', 'Thanos', 'george1@gmail.com', 'OWNER'),
       ('thano12', '34895266988', 'Thanos', 'Georgakopoulos', 'thanos2312@gmail.com', 'OWNER'),
       ('ioanna', 'alex4335', 'Ioanna', 'Alexopoulou', 'ioanna@gmail.com', 'OWNER'),
       ('admin', 'admin4556', 'Admin', 'Admin', 'admin14@gmail.com', 'FLOOR_MANAGER'),
       ('George12', 'george231299', 'Thanos', 'Korinos', 'ggeorgakopoulos.56@gmail.com', 'CUSTOMER'),
       ('Kostas1', '1tugiktorpe', 'Kostas', 'Papadopoulos', 'kostaspap1@gmail.com', 'CUSTOMER');

-- Retrieve user IDs
SET @owner_id = (select username from users where username = 'thanos23');
SET @manager_id = (select username from users where username = 'admin');
SET @customer_id = (select username from users where username = 'George12');
SET @customer2_id = (select username from users where username = 'Kostas1');

-- update RESTAURANT OWNER & MANAGER
update restaurants SET owner = @owner_id where id = @restaurant1_id;
update restaurants SET owner = @owner_id where id = @restaurant2_id;
update restaurants SET manager = @manager_id where id = @restaurant1_id;

-- INSERT REVIEW
insert into reviews (id, comment, rating, created_at, customer, restaurant_id)
values (1, 'The food was good', 'VERY_GOOD', '2025-05-01', @customer2_id, @restaurant1_id);

-- INSERT TABLE
insert into tables (id, table_number, capacity, restaurant_id)
values (1, 1, 4, @restaurant1_id);

-- -- -- -- INSERT INTO ADDRESS TABLE
-- -- INSERT INTO ADDRESS (street, number, city, postal_code, country)
-- -- VALUES ('Papagou', '90', 'Athens', '15772', 'Greece');
-- -- --
-- -- -- Assuming the ID is auto-generated, retrieve the last inserted address ID
-- -- SET @address_id = LAST_INSERT_ID();
--
-- -- -- -- INSERT INTO RESTAURANTS TABLE
-- -- INSERT INTO RESTAURANTS (name, cuisine_type, address_id, phone)
-- -- VALUES ('mike-restaurant', 'greek-cyprus-cuisine', @address_id, '2102384661'),
-- --        ('george-restaurant', 'italian-cuisine', @address_id, '2102384662');
--
-- -- -- Retrieve restaurant IDs
-- -- SET @restaurant1_id = (SELECT id FROM RESTAURANTS WHERE name = 'mike-restaurant');
-- -- SET @restaurant2_id = (SELECT id FROM RESTAURANTS WHERE name = 'george-restaurant');
-- --
-- -- -- INSERT INTO SCHEDULES TABLE
-- -- INSERT INTO general_schedule (day, open_time, close_time, restaurant_id)
-- -- VALUES ('MONDAY', '12:00:00', '20:30:00', @restaurant1_id),
-- --        ('SUNDAY', '12:00:00', '22:30:00', @restaurant2_id);
-- --
-- -- INSERT INTO special_schedule (date, open_time, close_time, restaurant_id)
-- -- VALUES ('12-25', '09:00:00', '16:00:00', @restaurant1_id);
-- --
-- -- -- INSERT INTO PEAK ZONES
-- -- INSERT INTO peak_zone (season, day, start_time, end_time, restaurant_id)
-- -- VALUES ('SUMMER', NULL, NULL, NULL, @restaurant1_id),
-- --        (NULL, 'MONDAY', '12:00:00', '16:00:00', @restaurant1_id);
-- --
-- -- -- INSERT USERS
-- -- INSERT INTO users (username, password, first_name, last_name, email, user_type)
-- -- VALUES ('thanos23', '123456789', 'Thanos', 'Thanos', 'thanos32@gmail.com', 'OWNER'),
-- --        ('thanos24', '232323239', 'Thanos', 'Thanos', 'george1@gmail.com', 'OWNER'),
-- --        ('thano12', '34895266988', 'Thanos', 'Georgakopoulos', 'thanos2312@gmail.com', 'OWNER'),
-- --        ('ioanna', 'alex4335', 'Ioanna', 'Alexopoulou', 'ioanna@gmail.com', 'OWNER'),
-- --        ('admin', 'admin4556', 'Admin', 'Admin', 'admin14@gmail.com', 'FLOOR_MANAGER'),
-- --        ('George12', 'george231299', 'Thanos', 'Korinos', 'ggeorgakopoulos.56@gmail.com', 'CUSTOMER'),
-- --        ('Kostas1', '1tugiktorpe', 'Kostas', 'Papadopoulos', 'kostaspap1@gmail.com', 'CUSTOMER');
--
-- insert into users (username, password, first_name, last_name, email, user_type)
-- values ('thanos23', '123456789', 'Thanos', 'Thanos', 'thanos32@gmail.com', 'OWNER'),
--        ('thanos24', '232323239', 'Thanos', 'Thanos', 'george1@gmail.com', 'OWNER'),
--        ('thano12', '34895266988', 'Thanos', 'Georgakopoulos', 'thanos2312@gmail.com', 'OWNER'),
--        ('ioanna', 'alex4335', 'Ioanna', 'Alexopoulou', 'ioanna@gmail.com', 'OWNER'),
--        ('admin', 'admin4556', 'Admin', 'Admin', 'admin14@gmail.com', 'FLOOR_MANAGER'),
--        ('George12', 'george231299', 'Thanos', 'Korinos', 'ggeorgakopoulos.56@gmail.com', 'CUSTOMER'),
--        ('Kostas1', '1tugiktorpe', 'Kostas', 'Papadopoulos', 'kostaspap1@gmail.com', 'CUSTOMER');
-- --
-- -- -- Retrieve user IDs
-- -- SET @owner_id = (SELECT id FROM users WHERE username = 'thanos23');
-- -- SET @manager_id = (SELECT id FROM users WHERE username = 'admin');
-- -- SET @customer_id = (SELECT id FROM users WHERE username = 'George12');
-- -- SET @customer2_id = (SELECT id FROM users WHERE username = 'Kostas1');
-- --
-- -- -- UPDATE RESTAURANT OWNER & MANAGER
-- -- UPDATE restaurant SET owner_id = @owner_id WHERE id = @restaurant1_id;
-- -- UPDATE restaurant SET owner_id = @owner_id WHERE id = @restaurant2_id;
-- -- UPDATE restaurant SET manager_id = @manager_id WHERE id = @restaurant1_id;
-- --
-- -- -- INSERT TELEPHONE NUMBER
-- -- INSERT INTO telephone_number (number, country_code, user_id)
-- -- VALUES ('99112233', 'CY', @customer_id);
-- --
-- -- -- INSERT REVIEW
-- -- insert into reviews (comment, rating, customer_id)
-- -- values ('The food was good', 'VERY_GOOD', @customer2_id);
--
--
--
-- INSERT INTO RESTAURANTS (id,name, cuisine_type)
-- VALUES (1,'mike-restaurant', 'greek-cyprus-cuisine'),
--        (2,'george-restaurant', 'italian-cuisine');
--
-- insert into reviews (id,comment, rating, restaurant_id, customer)
-- values (1,'The food was good', 'VERY_GOOD', 1, 'thanos23');
-- --
-- -- -- INSERT TABLE
-- -- INSERT INTO tables (table_number, capacity, restaurant_id)
-- -- VALUES (1, 4, @restaurant1_id);

