package pl.wsb.foodloop.reservation.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.foodloop.reservation.entity.Reservation;

import java.util.List;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    List<Reservation> findByFoodOffer_Name(String name);

}
