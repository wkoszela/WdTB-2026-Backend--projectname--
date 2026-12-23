package pl.wsb.library.loan.dto;

import pl.wsb.library.loan.repository.BookLoanCount;

// wiersz raportu P3: tytuł książki i liczba jej wypożyczeń
public record BookLoanCountDTO(String title, long loans) {

    // projekcja z repozytorium → DTO; projekcja nie wychodzi poza serwis
    public static BookLoanCountDTO from(BookLoanCount row) {
        return new BookLoanCountDTO(row.getTitle(), row.getLoans());
    }
}
