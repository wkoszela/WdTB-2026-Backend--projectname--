package pl.wsb.foodloop.pickup.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.foodloop.pickup.entity.Pickup;

public interface PickupRepository extends JpaRepository<Pickup, Long> {
}