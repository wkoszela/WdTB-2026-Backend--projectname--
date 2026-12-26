package pl.wsb.frontpro.guest.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.frontpro.guest.entity.Guest;

import java.util.Optional;

public interface GuestRepository extends JpaRepository<Guest, Long> {

    Optional<Guest> findByEmail(String email);
}
