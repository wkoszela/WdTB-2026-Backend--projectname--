package pl.wsb.zaklepmiejsce.booking.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;
import pl.wsb.zaklepmiejsce.booking.entity.DeskBooking;
import pl.wsb.zaklepmiejsce.desk.entity.DeskType;

import java.time.LocalDate;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P1DeskBookingRepositoryTest {

    @Autowired
    private DeskBookingRepository bookings;

    @Test
    @Sql("/sql/p1.sql")
    @DisplayName("P1 Rezerwacje biurek podanego typu, od najnowszej daty rezerwacji")
    void p1BookingsOfDeskType() {
        List<DeskBooking> found = bookings.findByDesk_DeskTypeOrderByBookingDateDesc(DeskType.HOT_DESK);

        assertThat(found).hasSize(3);
        assertThat(found)
                .extracting(DeskBooking::getBookingDate)
                .containsExactly(
                        LocalDate.of(2026, 11, 20),
                        LocalDate.of(2026, 11, 14),
                        LocalDate.of(2026, 11, 10));
    }
}