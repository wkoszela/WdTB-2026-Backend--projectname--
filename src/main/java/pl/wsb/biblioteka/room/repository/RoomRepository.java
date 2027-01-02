package pl.wsb.biblioteka.room.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import pl.wsb.biblioteka.reservation.entity.ReservationStatus;
import pl.wsb.biblioteka.room.entity.Room;

import java.util.List;

public interface RoomRepository extends JpaRepository<Room, Long> {
    List<Room> findByBuilding_City(String city);

    /** P2: salki, które mają co najmniej jedną rezerwację o podanym statusie; każda salka tylko raz. */
    @Query("""
            select distinct r
            from Reservation res join res.room r
            where res.status = :status
            order by r.name
            """)
    List<Room> withReservationStatus(@Param("status") ReservationStatus status);

    List<Room> findByCapacityGreaterThan(Long capacity);
}
