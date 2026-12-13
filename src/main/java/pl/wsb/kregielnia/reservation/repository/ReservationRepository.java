package pl.wsb.kregielnia.reservation.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import pl.wsb.kregielnia.reservation.entity.Reservation;

import java.util.List;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    interface AlleyReservationSummary {
        Integer getNumerAlejki();
        String getNazwaToru();
        Long getLiczbaRezerwacji();
    }

    List<Reservation> findByClient_Imie(String imie);

    // P1: rezerwacje toru o podanej nazwie, od najwcześniejszego terminu
    List<Reservation> findByBowlingAlley_NazwaToruOrderByTimestampAsc(String nazwaToru);

    @Query("""
            select r.bowlingAlley.numerAlejki as numerAlejki,
                   r.bowlingAlley.nazwaToru as nazwaToru,
                   count(r) as liczbaRezerwacji
            from Reservation r
            group by r.bowlingAlley.id, r.bowlingAlley.numerAlejki, r.bowlingAlley.nazwaToru
            order by count(r) desc, r.bowlingAlley.numerAlejki asc
            """)
    List<AlleyReservationSummary> findMostReservedAlleys();
}