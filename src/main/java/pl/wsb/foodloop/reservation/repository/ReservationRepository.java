package pl.wsb.foodloop.reservation.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import pl.wsb.foodloop.reservation.entity.Reservation;

import java.util.List;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    List<Reservation> findByFoodOffer_Name(String name);

    @Query("""
            SELECT f.name AS offerName,
                   COUNT(r) AS reservationCount,
                   SUM(r.quantity) AS reservedQuantity
            FROM Reservation r
            JOIN r.foodOffer f
            GROUP BY f.id, f.name
            ORDER BY SUM(r.quantity) DESC
            """)
    List<FoodOfferPopularity> findMostPopularOffers();
}