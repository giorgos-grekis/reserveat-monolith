-- This file allow to write SQL commands that will be emitted in test and dev.
-- The commands are commented as their support depends of the database
-- insert into myentity (id, field) values(1, 'field-1');
-- insert into myentity (id, field) values(2, 'field-2');
-- insert into myentity (id, field) values(3, 'field-3');
-- alter sequence myentity_seq restart with 4;0
-- DELETE EXISTING DATA
delete from reservations;
delete from reviews;
delete from peak_zones;
delete from schedules;
delete from tables;
delete from restaurants;
delete from users;
-- insert into RESTAURANTS TABLE
insert into restaurants (id, name, cuisine_type, phone_number)
values (
        1,
        'mike-restaurant',
        'greek-cyprus-cuisine',
        '2102384661'
    ),
    (
        2,
        'george-restaurant',
        'italian-cuisine',
        '2102384662'
    );
-- -- Retrieve restaurant IDs
SET @restaurant1_id = (
        select id
        from restaurants
        where name = 'mike-restaurant'
    );
SET @restaurant2_id = (
        select id
        from restaurants
        where name = 'george-restaurant'
    );
-- insert into SCHEDULES TABLE
insert into schedules (
        id,
        schedule_day,
        date,
        opening_time,
        closing_time,
        restaurant_id,
        type
    )
values (
        1,
        'MONDAY',
        NULL,
        '12:00:00',
        '20:30:00',
        @restaurant1_id,
        'GENERAL'
    ),
    (
        2,
        'SUNDAY',
        NULL,
        '12:00:00',
        '22:30:00',
        @restaurant2_id,
        'GENERAL'
    ),
    (
        3,
        NULL,
        '12-25',
        '09:00:00',
        '16:00:00',
        @restaurant1_id,
        'SPECIAL'
    );
-- insert into PEAK ZONES
insert into peak_zones (
        id,
        season,
        peak_day,
        time_from,
        time_to,
        restaurant_id
    )
values (1, 'SUMMER', NULL, NULL, NULL, @restaurant1_id),
    (
        2,
        NULL,
        'MONDAY',
        '12:00:00',
        '16:00:00',
        @restaurant1_id
    );
-- CREATE A SUPER_USER
insert into users (
        username,
        password,
        first_name,
        last_name,
        email,
        user_type
    )
values (
        'superUser',
        'superUser',
        'superUser',
        'superUser',
        'superUser@gmail.com',
        'OWNER'
    );
-- INSERT USERS
insert into users (
        username,
        password,
        first_name,
        last_name,
        email,
        user_type
    )
values (
        'thanos23',
        '123456789',
        'Thanos',
        'Thanos',
        'thanos32@gmail.com',
        'OWNER'
    ),
    (
        'thanos24',
        '232323239',
        'Thanos',
        'Thanos',
        'george1@gmail.com',
        'OWNER'
    ),
    (
        'thano12',
        '34895266988',
        'Thanos',
        'Georgakopoulos',
        'thanos2312@gmail.com',
        'OWNER'
    ),
    (
        'ioanna',
        'alex4335',
        'Ioanna',
        'Alexopoulou',
        'ioanna@gmail.com',
        'OWNER'
    ),
    (
        'admin',
        'admin4556',
        'Admin',
        'Admin',
        'admin14@gmail.com',
        'FLOOR_MANAGER'
    ),
    (
        'George12',
        'george231299',
        'Thanos',
        'Korinos',
        'ggeorgakopoulos.56@gmail.com',
        'CUSTOMER'
    ),
    (
        'Kostas1',
        '1tugiktorpe',
        'Kostas',
        'Papadopoulos',
        'kostaspap1@gmail.com',
        'CUSTOMER'
    );


-- customer with phone number
insert into users (username, password, first_name, last_name, email, user_type, phone_number)
values (
           'thanos234',
           '1234567890',
           'Thanos',
           'Thanos',
           'thanos324@gmail.com',
           'CUSTOMER',
           '+306912345678'
       );


-- Retrieve user IDs
SET @owner_id = (
        select username
        from users
        where username = 'thanos23'
    );
SET @manager_id = (
        select username
        from users
        where username = 'admin'
    );
SET @customer_id = (
        select username
        from users
        where username = 'George12'
    );
SET @customer2_id = (
        select username
        from users
        where username = 'Kostas1'
    );
-- update RESTAURANT OWNER & MANAGER
update restaurants
SET owner = @owner_id
where id = @restaurant1_id;
update restaurants
SET owner = @owner_id
where id = @restaurant2_id;
update restaurants
SET manager = @manager_id
where id = @restaurant1_id;
-- INSERT REVIEW
insert into reviews (
        id,
        comment,
        rating,
        created_at,
        customer,
        restaurant_id
    )
values (
        1,
        'The food was good',
        'VERY_GOOD',
        '2025-05-01',
        @customer2_id,
        @restaurant1_id
    );
-- INSERT TABLE
insert into tables (id, table_number, capacity, restaurant_id)
values (1, 1, 4, @restaurant1_id);


insert into tables (id, table_number, capacity, restaurant_id)
values (2, 1, 4, 2);


-- reservations
INSERT INTO reservations (id, people_amount, time_zone, reservation_time, current_status, created_at, table_id, customer, restaurant_id)
VALUES (100, 4, 'BRUNCH', '2025-04-01 19:30:00', 'CONFIRMED', '2025-03-22', 1, 'Kostas1',2);
