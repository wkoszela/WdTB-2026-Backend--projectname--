package pl.wsb.bojo.customer.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import pl.wsb.bojo.customer.entity.Customer;

import java.time.LocalDateTime;
import java.util.List;

public interface CustomerRepository extends JpaRepository<Customer, Long> {

    // P2 - Klienci posiadający rezerwacje w podanym okresie
    @Query("""
            SELECT DISTINCT c
            FROM Booking b
            JOIN b.customer c
            WHERE b.startAt BETWEEN :from AND :to
            """)
    List<Customer> findCustomersWithBookingsInPeriod(
            @Param("from") LocalDateTime from,
            @Param("to") LocalDateTime to
    );
}