package pl.wsb.bojo.facility.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.bojo.facility.entity.SportsFacility;

public interface SportsFacilityRepository extends JpaRepository<SportsFacility, Long> {
}
