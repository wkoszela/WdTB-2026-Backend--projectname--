package pl.wsb.frontpro.reservation.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.tuple;

@DataJpaTest
class P3ReservationRepositoryTest {

    @Autowired
    private ReservationRepository reservations;

    @Test
    @DisplayName("P3 Ile zarabia każdy pokój? Numer pokoju, liczba rezerwacji, suma wartości rezerwacji, od największej sumy.")
    void p3RevenuePerRoom() {
        List<RoomRevenue> rows = reservations.revenuePerRoom();

        assertThat(rows)
                .extracting(RoomRevenue::getRoomNumber, RoomRevenue::getReservations, r -> r.getRevenue().stripTrailingZeros())
                .containsExactly(
                        tuple("201", 1L, new BigDecimal("1260").stripTrailingZeros()),
                        tuple("101", 2L, new BigDecimal("1250").stripTrailingZeros()),
                        tuple("102", 2L, new BigDecimal("900").stripTrailingZeros()));
    }
}
