package pl.wsb.bojo.booking.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;
import pl.wsb.bojo.booking.projection.FacilityRevenueProjection;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P3BookingRepositoryTest {

    @Autowired
    private BookingRepository bookingRepository;

    @Test
    @Sql("/sql/p3.sql")
    @DisplayName("P3 Które obiekty przynoszą największy przychód?")
    void p3FacilityRevenueRanking() {

        List<FacilityRevenueProjection> found =
                bookingRepository.findFacilityRevenueRanking();

        // Sprawdzenie liczby obiektów
        assertThat(found).hasSize(3);

        // Sprawdzenie nazw i kolejności obiektów
        assertThat(found)
                .extracting(FacilityRevenueProjection::getFacilityName)
                .containsExactly(
                        "Boisko Piłkarskie Arena",
                        "Boisko Orlik Centrum",
                        "Hala Sportowa Zachód"
                );

        // Sprawdzenie liczby rezerwacji
        assertThat(found)
                .extracting(FacilityRevenueProjection::getBookingCount)
                .containsExactly(1L, 2L, 1L);

        // Sprawdzenie sum wartości rezerwacji
        assertThat(found.get(0).getTotalRevenue())
                .isEqualByComparingTo("600.00");

        assertThat(found.get(1).getTotalRevenue())
                .isEqualByComparingTo("480.00");

        assertThat(found.get(2).getTotalRevenue())
                .isEqualByComparingTo("150.00");
    }
}