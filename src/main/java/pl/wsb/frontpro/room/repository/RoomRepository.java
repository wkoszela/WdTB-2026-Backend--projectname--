package pl.wsb.frontpro.room.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import pl.wsb.frontpro.reservation.entity.ReservationStatus;
import pl.wsb.frontpro.room.entity.Room;

import java.util.List;

public interface RoomRepository extends JpaRepository<Room, Long> {

    @Query("""
            select distinct room
            from ReservationRoom rr
            join rr.room room
            join rr.reservation r
            where r.status = :status
            order by room.number
            """)
    List<Room> roomsWithReservationStatus(@Param("status") ReservationStatus status);
}
