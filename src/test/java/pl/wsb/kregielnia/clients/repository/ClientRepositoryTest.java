package pl.wsb.kregielnia.clients.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import pl.wsb.kregielnia.clients.entity.Client;

import java.time.LocalDateTime;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class ClientRepositoryTest {

    @Autowired
    private ClientRepository clientRepository;

    @Test
    @DisplayName("P2 Którzy klienci mają co najmniej jedną rezerwację toru z terminem w podanym okresie?")
    void shouldFindDistinctClientsWithReservationsInPeriod() {
        // given - szeroki zakres dat obejmujący rekordy z data.sql
        LocalDateTime from = LocalDateTime.of(2020, 1, 1, 0, 0);
        LocalDateTime to = LocalDateTime.of(2030, 12, 31, 23, 59);

        // when
        List<Client> result = clientRepository.findClientsWithReservationsBetween(from, to);

        // then
        assertThat(result).isNotEmpty();
        assertThat(result).doesNotHaveDuplicates();
    }
}