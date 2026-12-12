package pl.wsb.library.loan.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;
import pl.wsb.library.loan.entity.Loan;

import java.time.LocalDate;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P1LoanRepositoryTest {

    @Autowired
    private LoanRepository loans;

    @Test
    @Sql("/sql/p1.sql")
    @DisplayName("P1 Wypożyczenia czytelników mieszkających w podanym mieście, od najbliższego terminu zwrotu")
    void p1LoansOfReadersFromCity() {
        List<Loan> found = loans.findByReader_Address_CityOrderByDueDateAsc("Wrocław");

        // data.sql: trzy wypożyczenia czytelników z Wrocławia (wypożyczenie z Krakowa dodaje p1.sql i nie wchodzi do wyniku)
        assertThat(found).hasSize(3);
        assertThat(found).allSatisfy(l -> assertThat(l.getReader().getAddress().getCity()).isEqualTo("Wrocław"));
        // kolejność od najbliższego terminu zwrotu, a nie według id
        assertThat(found).extracting(Loan::getDueDate)
                .containsExactly(LocalDate.of(2026, 10, 4), LocalDate.of(2026, 10, 15), LocalDate.of(2026, 10, 24));
        assertThat(found.get(0).getReader().getFullName()).isEqualTo("Jan Nowak");

        // drugie miasto zwraca tylko swoje wypożyczenie
        assertThat(loans.findByReader_Address_CityOrderByDueDateAsc("Kraków"))
                .extracting(l -> l.getReader().getFullName())
                .containsExactly("Ewa Zielińska");
    }
}
