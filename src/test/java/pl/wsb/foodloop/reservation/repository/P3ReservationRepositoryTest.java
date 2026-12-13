package pl.wsb.foodloop.reservation.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P3ReservationRepositoryTest {

    @Autowired
    private ReservationRepository reservations;

    @Test
    @DisplayName("P3 Zestawienie najpopularniejszych ofert według liczby zarezerwowanych sztuk")
    void findMostPopularOffers() {

        List<FoodOfferPopularity> result =
                reservations.findMostPopularOffers();

        assertThat(result).hasSize(3);

        assertThat(result.get(0).getOfferName())
                .isEqualTo("Chleboteka");

        assertThat(result.get(0).getReservationCount())
                .isEqualTo(1L);

        assertThat(result.get(0).getReservedQuantity())
                .isEqualTo(2L);
    }
}