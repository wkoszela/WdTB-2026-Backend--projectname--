package pl.wsb.rezerwacja.booking.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;
import pl.wsb.rezerwacja.booking.entity.Booking;

import java.time.LocalDateTime;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P1BookingRepositoryTest {

    @Autowired
    private BookingRepository bookings;

    @Test
    @Sql("/sql/p1.sql")
    @DisplayName("P1 Jakie rezerwacje złożyła firma o podanej nazwie? Od najnowszego terminu.")
    void shouldFindBookingsByCompanyNameOrderedByNewest() {
        List<Booking> result = bookings.findByClient_CompanyNameOrderByStartTimeDesc("Tech Solutions");

        assertThat(result).hasSize(2);
        assertThat(result.get(0).getStartTime()).isEqualTo(LocalDateTime.of(2026, 11, 10, 10, 0));
        assertThat(result.get(1).getStartTime()).isEqualTo(LocalDateTime.of(2026, 11, 1, 10, 0));
    }
}