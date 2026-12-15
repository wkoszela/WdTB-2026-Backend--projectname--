package pl.wsb.rezerwacja.booking.application;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.wsb.rezerwacja.booking.dto.BookingResponseDTO;
import pl.wsb.rezerwacja.booking.entity.Booking;
import pl.wsb.rezerwacja.booking.repository.BookingRepository;

@Service
@Transactional(readOnly = true)
public class BookingDetailsService {

    private final BookingRepository bookings;

    public BookingDetailsService(BookingRepository bookings) {
        this.bookings = bookings;
    }

    public BookingResponseDTO byId(Long id) {
        return BookingResponseDTO.from(find(id));
    }

    @Transactional
    public BookingResponseDTO confirm(Long id) {
        Booking booking = find(id);
        booking.confirm();
        return BookingResponseDTO.from(booking);
    }

    private Booking find(Long id) {
        return bookings.findById(id)
                .orElseThrow(() -> new BookingNotFoundException(id));
    }
}