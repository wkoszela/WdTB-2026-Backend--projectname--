
-- =====================================================
-- LAB 01 - USER ACCOUNT
-- =====================================================

insert into user_account (email, display_name, role, created_at) values
    ('s902258@student.wroclaw.merito.pl', 'Jeremiasz', 'USER', current_timestamp),
    ('s692545@student.wroclaw.merito.pl', 'Bruno', 'USER', current_timestamp),
    ('indeks@student.wroclaw.merito.pl', 'Anonim', 'USER', current_timestamp);


-- =====================================================
-- LAB 03 - BAKERY
-- =====================================================

insert into bakery
    (name, street, city, postal_code, contact_email, active)
values
    ('Plon', 'Strachocińska 166', 'Wrocław', '51-518', 'plon@example.com', true),
    ('Chleboteka', 'Ruska 64/65', 'Wrocław', '50-079', 'chleboteka@example.com', true),
    ('Gniazdo', 'Świdnicka 36', 'Wrocław', '50-068', 'gniazdo@example.com', true);


-- =====================================================
-- LAB 03 - CATEGORY
-- =====================================================

insert into category (name, description, code, active) values
    ('Pieczywo', 'Chleby, bułki i bagietki', 'BREAD', true),
    ('Słodkie wypieki', 'Ciasta, croissanty i drożdżówki', 'SWEET', true),
    ('Zestawy mieszane', 'Paczki z różnymi produktami', 'MIXED', true);


-- =====================================================
-- LAB 03 - FOOD OFFER
-- =====================================================

insert into food_offer
    (name, description, price, quantity, pickup_deadline, status, bakery_id)
values
    ('Plon', 'Zestaw słodkości mix', 21.99, 5, '2026-11-26 18:00:00', 'AVAILABLE', 1),
    ('Chleboteka', 'Zestaw croissantów', 25.99, 3, '2026-11-26 19:00:00', 'AVAILABLE', 2),
    ('Gniazdo', 'Paczka - ciasta', 19.99, 0, '2026-11-26 17:00:00', 'SOLD_OUT', 3);


-- =====================================================
-- LAB 03 - RESERVATION
-- =====================================================

insert into reservation
    (customer_name, customer_email, quantity, reservation_date,
     status, food_offer_id, user_account_id)
values
    ('Adam Orzeł', 'adamo@gmail.com', 1, '2026-11-23 10:30:00',
     'CONFIRMED', 1, 1),

    ('Anna Nowacka', '22anna@vp.pl', 2, '2026-11-23 11:15:00',
     'PENDING', 2, 2),

    ('Piotr Wisniakiewicz', 'piotrula123@wp.pl', 1, '2026-11-23 12:00:00',
     'COMPLETED', 3, 3);


-- =====================================================
-- LAB 03 - PICKUP
-- =====================================================

insert into pickup
    (pickup_date, pickup_code, customer_name, confirmed,
     street, city, postal_code, country, reservation_id)
values
    ('2026-11-26 17:00:00', 'FL001', 'Adam Orzeł', true,
     'Strachocińska 166', 'Wrocław', '51-518', 'Poland', 1),

    ('2026-11-26 18:00:00', 'FL002', 'Anna Nowacka', false,
     'Ruska 64/65', 'Wrocław', '50-079', 'Poland', 2),

    ('2026-11-26 19:00:00', 'FL003', 'Piotr Wisniakiewicz', true,
     'Świdnicka 36', 'Wrocław', '50-068', 'Poland', 3);


-- =====================================================
-- LAB 03 - FOOD OFFER CATEGORY (MANY TO MANY)
-- =====================================================

insert into food_offer_category (food_offer_id, category_id) values
    (1, 2),
    (1, 3),
    (2, 2),
    (3, 2);
