package pl.wsb.rezerwacja.booking.application;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.wsb.rezerwacja.booking.dto.BookingResponseDTO;
import pl.wsb.rezerwacja.booking.dto.NewBookingRequestDTO;
import pl.wsb.rezerwacja.booking.entity.Booking;
import pl.wsb.rezerwacja.booking.repository.BookingRepository;
import pl.wsb.rezerwacja.client.entity.Client;
import pl.wsb.rezerwacja.client.repository.ClientRepository;
import pl.wsb.rezerwacja.room.entity.Room;
import pl.wsb.rezerwacja.room.repository.RoomRepository;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class BookingCreateService {

    private final BookingRepository bookings;
    private final RoomRepository rooms;
    private final ClientRepository clients;

    public BookingCreateService(BookingRepository bookings, RoomRepository rooms, ClientRepository clients) {
        this.bookings = bookings;
        this.rooms = rooms;
        this.clients = clients;
    }

    public List<BookingResponseDTO> all() {
        return bookings.findAll().stream()
                .map(BookingResponseDTO::from)
                .toList();
    }

    @Transactional
    public BookingResponseDTO create(NewBookingRequestDTO req) {
        Room room = rooms.findById(req.getRoomId())
                .orElseThrow(() -> new IllegalArgumentException("Brak sali o id: " + req.getRoomId()));
        Client client = clients.findById(req.getClientId())
                .orElseThrow(() -> new IllegalArgumentException("Brak klienta o id: " + req.getClientId()));

        Booking booking = new Booking(
                room,
                client,
                req.getStartTime(),
                req.getEndTime(),
                req.getTotalPrice(),
                false
        );

        return BookingResponseDTO.from(bookings.save(booking));
    }
}