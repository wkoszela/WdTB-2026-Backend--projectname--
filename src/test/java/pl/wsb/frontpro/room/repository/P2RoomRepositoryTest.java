package pl.wsb.frontpro.room.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import pl.wsb.frontpro.reservation.entity.ReservationStatus;
import pl.wsb.frontpro.room.entity.Room;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P2RoomRepositoryTest {

    @Autowired
    private RoomRepository rooms;

    @Test
    @DisplayName("P2 Które pokoje mają co najmniej jedną rezerwację o podanym statusie? Każdy pokój tylko raz.")
    void p2RoomsWithReservationStatus() {
        List<Room> cancelled = rooms.roomsWithReservationStatus(ReservationStatus.CANCELLED);
        assertThat(cancelled).extracting(Room::getNumber).containsExactly("101", "102");

        List<Room> checkedIn = rooms.roomsWithReservationStatus(ReservationStatus.CHECKED_IN);
        assertThat(checkedIn).extracting(Room::getNumber).containsExactly("102");
    }
}
