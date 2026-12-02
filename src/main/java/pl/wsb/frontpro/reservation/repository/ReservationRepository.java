package pl.wsb.frontpro.reservation.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import pl.wsb.frontpro.reservation.entity.Reservation;

import java.util.List;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    List<Reservation> findByGuest_LastNameOrderByCheckInDesc(String lastName);

    @Query("""
            select room.number as roomNumber,
                   count(r) as reservations,
                   sum(rr.pricePerNight * ((r.checkOut - r.checkIn) by day)) as revenue
            from ReservationRoom rr
            join rr.reservation r
            join rr.room room
            group by room.number
            order by sum(rr.pricePerNight * ((r.checkOut - r.checkIn) by day)) desc
            """)
    List<RoomRevenue> revenuePerRoom();
}
