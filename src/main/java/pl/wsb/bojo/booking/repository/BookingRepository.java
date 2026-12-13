package pl.wsb.bojo.booking.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import pl.wsb.bojo.booking.entity.Booking;
import pl.wsb.bojo.booking.projection.FacilityRevenueProjection;

import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {

    List<Booking> findByFacility_Name(String name);

    List<Booking> findByCustomer_Email(String email);

    @Query("SELECT b FROM Booking b JOIN b.facility f WHERE f.name = :facilityName")
    List<Booking> findBookingsByFacilityName(@Param("facilityName") String facilityName);
    // P1 - Rezerwacje obiektów w podanym mieście, od najbliższego terminu
    List<Booking> findByFacility_Address_CityOrderByStartAtAsc(String city);

    // P3 - Ranking obiektów sportowych według przychodów
    @Query("""
        SELECT f.name AS facilityName,
               COUNT(b.id) AS bookingCount,
               SUM(b.totalPrice) AS totalRevenue
        FROM Booking b
        JOIN b.facility f
        GROUP BY f.id, f.name
        ORDER BY SUM(b.totalPrice) DESC
        """)
    List<FacilityRevenueProjection> findFacilityRevenueRanking();
}