package pl.wsb.zaklepmiejsce.booking.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.zaklepmiejsce.booking.entity.DeskBooking;
import pl.wsb.zaklepmiejsce.desk.entity.DeskType;

import java.util.List;

public interface DeskBookingRepository extends JpaRepository<DeskBooking, Long> {

    List<DeskBooking> findByDesk_Code(String code);

    List<DeskBooking> findByUserAccount_Email(String email);

    List<DeskBooking> findByDesk_DeskTypeOrderByBookingDateDesc(DeskType deskType);

}
