package pl.wsb.library.loan.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.tuple;

@DataJpaTest
class P3LoanRepositoryTest {

    @Autowired
    private LoanRepository loans;

    @Test
    @Sql("/sql/p3.sql")
    @DisplayName("P3 Ile razy wypożyczono każdą książkę: tytuł i liczba wypożyczeń, od najczęściej wypożyczanej")
    void p3LoansPerBook() {
        List<BookLoanCount> rows = loans.loansPerBook();

        // data.sql: po 1 wypożyczeniu na książkę; p3.sql dopisuje 2 wypożyczenia „Lalki”
        assertThat(rows)
                .extracting(BookLoanCount::getTitle, BookLoanCount::getLoans)
                .containsExactly(
                        tuple("Lalka", 3L),
                        tuple("Ostatnie życzenie", 1L),
                        tuple("Rok 1984", 1L));
    }
}
