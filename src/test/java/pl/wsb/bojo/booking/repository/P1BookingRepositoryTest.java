package pl.wsb.bojo.booking.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import pl.wsb.bojo.booking.entity.Booking;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P1BookingRepositoryTest {

    @Autowired
    private BookingRepository bookingRepository;

    @Test
    @DisplayName("P1 Jakie rezerwacje dotyczą obiektów sportowych w podanym mieście? Od najbliższego terminu.")
    void p1BookingsByCity() {

        List<Booking> found = bookingRepository
                .findByFacility_Address_CityOrderByStartAtAsc("Wrocław");

        // Sprawdzenie liczby rezerwacji
        assertThat(found).hasSize(3);

        // Sprawdzenie miasta
        assertThat(found).allSatisfy(booking ->
                assertThat(booking.getFacility().getAddress().getCity())
                        .isEqualTo("Wrocław"));

        // Sprawdzenie kolejności rezerwacji
        assertThat(found)
                .extracting(Booking::getStartAt)
                .isSorted();

        // Sprawdzenie miasta bez rezerwacji
        assertThat(bookingRepository
                .findByFacility_Address_CityOrderByStartAtAsc("Poznań"))
                .isEmpty();
    }
}