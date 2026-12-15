package pl.wsb.rezerwacja.booking.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P3BookingRepositoryTest {

    @Autowired
    private BookingRepository bookings;

    @Test
    @DisplayName("P3 Które sale przynoszą największy przychód? Wynik: nazwa sali, liczba rezerwacji, suma ich wartości, od największej sumy.")
    void shouldCalculateRevenueByRoomOrderedDesc() {
        List<BookingRepository.RoomRevenueSummary> result = bookings.findRoomRevenueSummary();

        assertThat(result).hasSize(2);

        assertThat(result.get(0).getRoomName()).isEqualTo("Sala Diamentowa");
        assertThat(result.get(0).getBookingsCount()).isEqualTo(2L);
        assertThat(result.get(0).getTotalRevenue()).isEqualByComparingTo("840.00");

        assertThat(result.get(1).getRoomName()).isEqualTo("Biuro 101");
        assertThat(result.get(1).getBookingsCount()).isEqualTo(1L);
        assertThat(result.get(1).getTotalRevenue()).isEqualByComparingTo("560.00");
    }
}