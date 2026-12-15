package pl.wsb.rezerwacja.booking.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import pl.wsb.rezerwacja.booking.entity.Booking;

import java.math.BigDecimal;
import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {

    List<Booking> findByRoom_Name(String roomName);

    List<Booking> findByClient_Email(String email);

    List<Booking> findByClient_CompanyNameOrderByStartTimeDesc(String companyName);

    @Query("""
            select r.name as roomName, count(b) as bookingsCount, sum(b.totalPrice) as totalRevenue
            from Booking b join b.room r
            group by r.name
            order by sum(b.totalPrice) desc
            """)
    List<RoomRevenueSummary> findRoomRevenueSummary();

    interface RoomRevenueSummary {
        String getRoomName();
        long getBookingsCount();
        BigDecimal getTotalRevenue();
    }
}