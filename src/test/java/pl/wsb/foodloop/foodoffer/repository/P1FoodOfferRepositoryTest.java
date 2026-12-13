package pl.wsb.foodloop.foodoffer.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;

import pl.wsb.foodloop.foodoffer.entity.FoodOffer;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P1FoodOfferRepositoryTest {

    @Autowired
    private FoodOfferRepository foodOffers;

    @Test
    @DisplayName("P1 Oferty piekarni z podanego miasta, od najbliższego terminu odbioru")
    void findOffersByBakeryCity() {
        List<FoodOffer> found =
                foodOffers.findByBakery_CityOrderByPickupDeadlineAsc("Wrocław");

        assertThat(found).isNotEmpty();

        assertThat(found)
                .isSortedAccordingTo((a, b) ->
                        a.getPickupDeadline().compareTo(b.getPickupDeadline()));
    }
}