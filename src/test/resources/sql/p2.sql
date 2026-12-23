-- Dodatkowe dane tylko dla testu P2 (data.sql zostaje bez zmian).
-- W data.sql jest jedno wypożyczenie OVERDUE (książka 3, Rok 1984). Dopisujemy:
--   drugie OVERDUE tej samej książki: sprawdza, że książka pojawia się tylko raz (distinct),
--   OVERDUE innej książki (1, Ostatnie życzenie): sprawdza, że wynik ma kilka książek.
insert into loan
    (book_id, reader_id, loan_date, due_date, return_date, status, notes) values
    (3, 3, '2026-09-25', '2026-10-09', null, 'OVERDUE', 'Drugie przeterminowane wypożyczenie'),
    (1, 2, '2026-09-28', '2026-10-12', null, 'OVERDUE', 'Przekroczony termin zwrotu');
