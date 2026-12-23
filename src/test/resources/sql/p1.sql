-- Dane dodatkowe tylko dla testu P1 (data.sql zostaje bez zmian).
-- Czytelniczka z innego miasta: jej wypożyczenie nie może trafić do wyniku dla Wrocławia.
insert into reader (full_name, email, registered_on, active, street, city, postal_code, user_account_id)
values ('Ewa Zielińska', 'ewa.zielinska@example.com', '2026-10-20', true, 'Floriańska 3', 'Kraków', '31-019', null);

insert into loan (book_id, reader_id, loan_date, due_date, return_date, status, notes)
select b.id, r.id, '2026-10-21', '2026-11-04', null, 'ACTIVE', 'Wypożyczenie spoza Wrocławia'
from book b, reader r
where b.isbn = '9788375780635' and r.email = 'ewa.zielinska@example.com';
