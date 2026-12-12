-- Dodatkowe dane tylko dla testu P3: w data.sql każda książka ma jedno wypożyczenie,
-- więc dopisujemy dwa zakończone wypożyczenia „Lalki” (book_id = 2), żeby sprawdzić sortowanie.
insert into loan (book_id, reader_id, loan_date, due_date, return_date, status, notes) values
    (2, 2, '2026-09-01', '2026-09-15', '2026-09-14', 'RETURNED', 'Test P3'),
    (2, 3, '2026-08-01', '2026-08-15', '2026-08-10', 'RETURNED', 'Test P3');
