package pl.wsb.rezerwacja.room.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import pl.wsb.rezerwacja.room.entity.Room;

import java.time.LocalDateTime;
import java.util.List;

public interface RoomRepository extends JpaRepository<Room, Long> {

    @Query("""
            select distinct r
            from Booking b join b.room r
            where b.startTime between :from and :to
            """)
    List<Room> findRoomsWithBookingsBetween(@Param("from") LocalDateTime from, @Param("to") LocalDateTime to);
}