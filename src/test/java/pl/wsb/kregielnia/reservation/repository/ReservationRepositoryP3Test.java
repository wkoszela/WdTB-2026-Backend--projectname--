package pl.wsb.kregielnia.reservation.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class ReservationRepositoryP3Test {

    @Autowired
    private ReservationRepository reservationRepository;

    @Test
    @DisplayName("P3 - zestawienie najczęściej rezerwowanych torów na danych z data.sql")
    void shouldReturnMostReservedAlleysOrderedByReservationCountDesc() {
        List<ReservationRepository.AlleyReservationSummary> result =
                reservationRepository.findMostReservedAlleys();

        assertThat(result).hasSize(3);
        assertThat(result)
                .allSatisfy(row -> {
                    assertThat(row.getNumerAlejki()).isNotNull();
                    assertThat(row.getNazwaToru()).isNotBlank();
                    assertThat(row.getLiczbaRezerwacji()).isEqualTo(1L);
                });
        assertThat(result.get(0).getNumerAlejki()).isEqualTo(1);
    }
}