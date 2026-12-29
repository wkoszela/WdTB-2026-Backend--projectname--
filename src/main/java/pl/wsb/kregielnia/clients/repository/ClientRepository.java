package pl.wsb.kregielnia.clients.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import pl.wsb.kregielnia.clients.entity.Client;

import java.time.LocalDateTime;
import java.util.List;

public interface ClientRepository extends JpaRepository<Client, Long> {

    @Query("""
           select distinct c
           from Reservation r join r.client c
           where r.timestamp between :from and :to
           """)
    List<Client> findClientsWithReservationsBetween(
            @Param("from") LocalDateTime from,
            @Param("to") LocalDateTime to
    );
}