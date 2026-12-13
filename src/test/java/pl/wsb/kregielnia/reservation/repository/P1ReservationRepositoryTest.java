package pl.wsb.kregielnia.reservation.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;
import pl.wsb.kregielnia.reservation.entity.Reservation;

import java.time.LocalDateTime;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P1ReservationRepositoryTest {

    @Autowired
    private ReservationRepository reservationRepository;

    @Test
    @Sql("/sql/p1.sql")
    @DisplayName("P1 Jakie rezerwacje dotyczą toru o podanej nazwie? Od najwcześniejszego terminu rezerwacji")
    void shouldFindReservationsOfAlleyByNameOrderedByTimestampAsc() {
        // when
        List<Reservation> result = reservationRepository.findByBowlingAlley_NazwaToruOrderByTimestampAsc("Tor Mistrzów");

        // then - 1 rezerwacja z data.sql + 2 z p1.sql, wszystkie na Torze Mistrzów, od najwcześniejszej
        assertThat(result).hasSize(3);
        assertThat(result)
                .extracting(Reservation::getTimestamp)
                .containsExactly(
                        LocalDateTime.of(2026, 10, 25, 10, 0),
                        LocalDateTime.of(2026, 10, 27, 16, 0),
                        LocalDateTime.of(2026, 10, 29, 12, 0)
                );
        assertThat(result)
                .allSatisfy(r -> assertThat(r.getBowlingAlley().getNazwaToru()).isEqualTo("Tor Mistrzów"));
    }

    @Test
    @DisplayName("P1 Tor bez rezerwacji o podanej nazwie zwraca pustą listę")
    void shouldReturnEmptyListForUnknownAlley() {
        assertThat(reservationRepository.findByBowlingAlley_NazwaToruOrderByTimestampAsc("Nieistniejący tor")).isEmpty();
    }
}