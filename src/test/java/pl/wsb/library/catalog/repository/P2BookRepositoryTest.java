package pl.wsb.library.catalog.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;
import pl.wsb.library.catalog.entity.Book;
import pl.wsb.library.loan.entity.LoanStatus;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P2BookRepositoryTest {

    @Autowired
    private BookRepository books;

    @Test
    @DisplayName("P2 Które książki mają co najmniej jedno wypożyczenie o podanym statusie (np. OVERDUE)? Każda książka tylko raz.")
    @Sql("/sql/p2.sql")
    void p2BooksWithLoanStatus() {
        List<Book> found = books.booksWithLoanStatus(LoanStatus.OVERDUE);

        // Rok 1984 ma dwa wypożyczenia OVERDUE, a występuje raz; Ostatnie życzenie ma jedno
        assertThat(found)
                .extracting(Book::getTitle)
                .containsExactly("Ostatnie życzenie", "Rok 1984");
    }

    @Test
    @DisplayName("P2 Status bez wypożyczeń (CANCELLED) daje pustą listę")
    void p2NoBooksForUnusedStatus() {
        assertThat(books.booksWithLoanStatus(LoanStatus.CANCELLED)).isEmpty();
    }

    @Test
    @DisplayName("P2 Na samych danych z data.sql: ACTIVE ma tylko Lalka")
    void p2ActiveLoansFromDataSql() {
        assertThat(books.booksWithLoanStatus(LoanStatus.ACTIVE))
                .extracting(Book::getTitle)
                .containsExactly("Lalka");
    }
}
