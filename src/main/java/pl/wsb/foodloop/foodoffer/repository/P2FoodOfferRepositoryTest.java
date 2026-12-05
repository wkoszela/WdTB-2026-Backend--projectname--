package pl.wsb.foodloop.foodoffer.repository;

@DataJpaTest
class P2FoodOfferRepositoryTest {

    @Autowired
    private FoodOfferRepository offers;

    @Test
    @DisplayName("P2 Oferty z co najmniej jedną rezerwacją o statusie CONFIRMED, każda tylko raz")
    void p2OffersWithConfirmedReservation() {
        List<FoodOffer> found = offers.findOffersWithReservationStatus(ReservationStatus.CONFIRMED);

        assertThat(found).hasSize(2);
    }
}