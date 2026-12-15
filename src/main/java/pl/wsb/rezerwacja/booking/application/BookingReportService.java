
package pl.wsb.rezerwacja.booking.application;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.wsb.rezerwacja.booking.dto.RoomRevenueDTO;
import pl.wsb.rezerwacja.booking.entity.Booking;
import pl.wsb.rezerwacja.booking.repository.BookingRepository;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class BookingReportService {

    private final BookingRepository bookings;

    public BookingReportService(BookingRepository bookings) {
        this.bookings = bookings;
    }

    public List<RoomRevenueDTO> revenueReport() {
        return bookings.findRoomRevenueSummary().stream()
                .map(s -> new RoomRevenueDTO(
                        s.getRoomName(),
                        s.getBookingsCount(),
                        s.getTotalRevenue()))
                .toList();
    }

    @Transactional
    public void delete(Long id) {
        Booking booking = bookings.findById(id)
                .orElseThrow(() -> new BookingNotFoundException(id));

        if (Boolean.TRUE.equals(booking.getConfirmed())) {
            throw new BookingAlreadyConfirmedException(id);
        }

        bookings.delete(booking);
    }
}
