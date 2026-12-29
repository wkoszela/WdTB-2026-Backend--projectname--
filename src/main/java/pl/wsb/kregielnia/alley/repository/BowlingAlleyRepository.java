package pl.wsb.kregielnia.alley.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.kregielnia.alley.entity.BowlingAlley;

public interface BowlingAlleyRepository extends JpaRepository<BowlingAlley, Long> {
}