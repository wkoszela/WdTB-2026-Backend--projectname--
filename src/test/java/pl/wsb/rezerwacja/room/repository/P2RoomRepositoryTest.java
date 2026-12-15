package pl.wsb.rezerwacja.room.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import pl.wsb.rezerwacja.room.entity.Room;

import java.time.LocalDateTime;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P2RoomRepositoryTest {

    @Autowired
    private RoomRepository rooms;

    @Test
    @DisplayName("P2 Które sale mają co najmniej jedną rezerwację rozpoczynającą się w podanym okresie? Każda sala tylko raz.")
    void shouldFindDistinctRoomsWithBookingsInPeriod() {
        LocalDateTime from = LocalDateTime.of(2026, 11, 1, 0, 0);
        LocalDateTime to = LocalDateTime.of(2026, 11, 4, 0, 0);

        List<Room> result = rooms.findRoomsWithBookingsBetween(from, to);

        assertThat(result).hasSize(2);
        assertThat(result).extracting(Room::getName)
                .containsExactlyInAnyOrder("Sala Diamentowa", "Biuro 101");
    }
}