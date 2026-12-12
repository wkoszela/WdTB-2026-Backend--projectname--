package pl.wsb.library.loan.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import pl.wsb.library.loan.entity.Loan;

import java.util.List;

public interface  LoanRepository extends JpaRepository<Loan, Long> {

    // wypożyczenia czytelnika o podanym imieniu i nazwisku (zapytanie przez relację Loan.reader)
    List<Loan> findByReader_FullName(String fullName);

    // wypożyczenia książki o podanym numerze ISBN (zapytanie przez relację Loan.book)
    List<Loan> findByBook_Isbn(String isbn);

    // P1: wypożyczenia czytelników mieszkających w podanym mieście, od najbliższego terminu zwrotu
    List<Loan> findByReader_Address_CityOrderByDueDateAsc(String city);

    // P3: ile razy wypożyczono każdą książkę; od najczęściej wypożyczanej, przy remisie alfabetycznie
    @Query("""
            select b.title as title, count(l) as loans
            from Loan l join l.book b
            group by b.title
            order by count(l) desc, b.title asc
            """)
    List<BookLoanCount> loansPerBook();
}
