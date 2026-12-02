-- Dane startowe aplikacji. Tabele tworzy Hibernate z encji, a ten plik Spring Boot uruchamia zaraz potem.

-- LAB 01: dopiszcie tu konta wszystkich osób z zespołu (reguła R1.03).
insert into user_account (email, display_name, role, created_at) values
    ('s026169@student.wroclaw.merito.pl',   'Maciej',   'ADMIN',    current_timestamp),
    ('wrx82208@student.wroclaw.merito.pl',  'Olaf',  'USER',    current_timestamp),
    ('d123456@student.wroclaw.merito.pl',       'Dummy', 'USER', current_timestamp);

-- ===== LAB 02 · room =====
insert into room (number, floor, capacity, price_per_night, status) values
    ('101', 1, 2, 250.00, 'AVAILABLE'),
    ('102', 1, 1, 180.00, 'OCCUPIED'),
    ('201', 2, 4, 420.00, 'CLEANING'),
    ('305', 3, 2, 300.00, 'OUT_OF_SERVICE');

-- ===== LAB 02 · guest =====
insert into guest (first_name, last_name, email, phone, street, city, postal_code, country) values
    ('Anna', 'Kowalska', 'anna.kowalska@example.com', '123456788', 'Ruska 12', 'Wrocław', '50-079', 'Polska'),
    ('Jan', 'Nowak', 'jan.nowak@example.com', '123456789',   'Miła 2', 'Wrocław', '50-300', 'Polska'),
    ('Ewa', 'Wiśniewska', 'ewa.wisniewska@example.com', '123456790', 'Świdnicka 3/4', 'Wrocław', '50-066', 'Polska');

-- ===== LAB 02 · reservation =====
insert into reservation (check_in, check_out, guests_count, total_price, status, created_at, guest_id, user_account_id) values
    ('2026-11-20', '2026-11-23', 2, 1290.00, 'CANCELLED', '2026-11-01 10:15:00', 1, 1),
    ('2026-11-14', '2026-11-16', 1, 360.00, 'CHECKED_IN', '2026-11-05 14:30:00', 2, 2),
    ('2026-12-24', '2026-12-27', 4, 1260.00, 'PENDING', '2026-11-10 09:00:00', 3, 1),
    ('2026-10-10', '2026-10-12', 2, 500.00, 'CHECKED_OUT', '2026-10-01 12:00:00', 1, 2);

-- ===== LAB 03 · reservation_room =====
insert into reservation_room (reservation_id, room_id, price_per_night, guests_count) values
    (1, 1, 250.00, 1),
    (1, 2, 180.00, 1),
    (2, 2, 180.00, 1),
    (3, 3, 420.00, 4),
    (4, 1, 250.00, 2);

-- ===== LAB 03 · hotel_service =====
insert into hotel_service (name, description, price, user_account_id) values
    ('Śniadanie', 'Śniadanie w formie bufetu', 45.00, 1),
    ('Parking', 'Miejsce parkingowe na dobę', 30.00, 1),
    ('Spa', 'Wejście do strefy spa', 80.00, 2),
    ('Transfer z lotniska', 'Przejazd z lotniska do hotelu', 120.00, 1);

-- ===== LAB 03 · reservation_hotel_service =====
insert into reservation_hotel_service (reservation_id, hotel_service_id, quantity, note) values
    (2, 1, 3, null),
    (2, 2, 1, 'Samochód osobowy'),
    (2, 1, 3, 'Dwoje dzieci'),
    (3, 3, 4, null),
    (4, 2, 2, null);

-- ===== LAB 03 · invoice =====
insert into invoice (number, issued_at, net, gross, reservation_id) values
    ('IN/2026/11/001', '2026-11-14', 333.33, 360.00, 2),
    ('IN/2026/11/002', '2026-11-10', 1166.67, 1260.00, 3),
    ('IN/2026/10/001', '2026-10-12', 462.96, 500.00, 4);
