
package pl.wsb.foodloop.foodoffer.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import pl.wsb.foodloop.foodoffer.entity.FoodOffer;
import pl.wsb.foodloop.reservation.entity.ReservationStatus;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P2FoodOfferRepositoryTest {

    @Autowired
    private FoodOfferRepository offers;

    @Test
    @DisplayName("P2 Oferty z co najmniej jedną rezerwacją o statusie CONFIRMED, każda tylko raz")
    void p2OffersWithConfirmedReservation() {
        List<FoodOffer> found = offers.findOffersWithReservationStatus(ReservationStatus.CONFIRMED);

        assertThat(found).hasSize(1);
    }
}
