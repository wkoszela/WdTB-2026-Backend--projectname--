package pl.wsb.frontpro.reservation.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import pl.wsb.frontpro.reservation.entity.Reservation;

import java.time.LocalDate;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P1ReservationRepositoryTest {

    @Autowired
    private ReservationRepository reservations;

    @Test
    @DisplayName("P1 Jakie rezerwacje ma gość o podanym nazwisku? Od najnowszej daty przyjazdu.")
    void p1ReservationsOfGuestByLastName() {
        List<Reservation> found = reservations.findByGuest_LastNameOrderByCheckInDesc("Kowalska");

        assertThat(found)
                .extracting(Reservation::getCheckIn)
                .containsExactly(LocalDate.of(2026, 11, 20), LocalDate.of(2026, 10, 10));
    }
}
