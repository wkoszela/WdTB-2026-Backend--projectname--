package pl.wsb.gym.reservation.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.gym.reservation.entity.ClassReservation;

public interface ClassReservationRepository extends JpaRepository<ClassReservation, Long> {
}