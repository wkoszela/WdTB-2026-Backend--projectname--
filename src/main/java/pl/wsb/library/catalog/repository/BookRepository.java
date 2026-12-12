package pl.wsb.library.catalog.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import pl.wsb.library.catalog.entity.Book;
import pl.wsb.library.loan.entity.LoanStatus;

import java.util.List;

public interface BookRepository extends JpaRepository<Book, Long> {

    // P2: książki, które mają co najmniej jedno wypożyczenie o podanym statusie; każda książka tylko raz
    @Query("""
            select distinct b
            from Loan l join l.book b
            where l.status = :status
            order by b.title
            """)
    List<Book> booksWithLoanStatus(@Param("status") LoanStatus status);

    // czy jest już książka o tym numerze ISBN
    boolean existsByIsbn(String isbn);
}
