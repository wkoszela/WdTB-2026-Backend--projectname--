package pl.wsb.bojo.customer.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;
import pl.wsb.bojo.customer.entity.Customer;

import java.time.LocalDateTime;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P2CustomerRepositoryTest {

    @Autowired
    private CustomerRepository customerRepository;

    @Test
    @Sql("/sql/p2.sql")
    @DisplayName("P2 Którzy klienci mają co najmniej jedną rezerwację rozpoczynającą się w podanym okresie? Każdy klient tylko raz.")
    void p2CustomersWithBookingsInPeriod() {

        LocalDateTime from = LocalDateTime.of(2026, 11, 4, 0, 0);
        LocalDateTime to = LocalDateTime.of(2026, 11, 5, 23, 59);

        List<Customer> found = customerRepository
                .findCustomersWithBookingsInPeriod(from, to);

        // Sprawdzenie liczby klientów
        assertThat(found).hasSize(2);

        // Sprawdzenie, czy zwrócono właściwych klientów
        assertThat(found)
                .extracting(Customer::getEmail)
                .containsExactlyInAnyOrder(
                        "jan.kowalski@example.com",
                        "adam.nowak@example.com"
                );

        // Sprawdzenie braku duplikatów
        assertThat(found)
                .extracting(Customer::getId)
                .doesNotHaveDuplicates();
    }
}
