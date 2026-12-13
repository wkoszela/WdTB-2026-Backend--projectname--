package pl.wsb.foodloop.bakery.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.foodloop.bakery.entity.Bakery;

public interface BakeryRepository extends JpaRepository<Bakery, Long> {
}