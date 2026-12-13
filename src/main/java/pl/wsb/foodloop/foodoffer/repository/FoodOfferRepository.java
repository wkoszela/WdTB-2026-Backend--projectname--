package pl.wsb.foodloop.foodoffer.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import pl.wsb.foodloop.foodoffer.entity.FoodOffer;
import pl.wsb.foodloop.reservation.entity.ReservationStatus;

import java.util.List;

public interface FoodOfferRepository extends JpaRepository<FoodOffer, Long> {

    List<FoodOffer> findByBakery_CityOrderByPickupDeadlineAsc(String city);

    @Query("""
        select distinct o
        from FoodOffer o
        join Reservation r on r.foodOffer = o
        where r.status = :status
        """)
    List<FoodOffer> findOffersWithReservationStatus(@Param("status") ReservationStatus status);

}