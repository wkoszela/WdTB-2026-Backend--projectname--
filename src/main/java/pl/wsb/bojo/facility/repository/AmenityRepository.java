package pl.wsb.bojo.facility.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.bojo.facility.entity.Amenity;

public interface AmenityRepository extends JpaRepository<Amenity, Long> {

}