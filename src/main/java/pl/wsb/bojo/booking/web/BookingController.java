package pl.wsb.bojo.booking.web;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import pl.wsb.bojo.booking.application.BookingService;
import pl.wsb.bojo.booking.dto.BookingResponseDTO;
import pl.wsb.bojo.booking.dto.NewBookingRequestDTO;

import java.util.List;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    private final BookingService service;

    public BookingController(BookingService service) {
        this.service = service;
    }

    // GET - pobranie wszystkich rezerwacji
    @GetMapping
    public List<BookingResponseDTO> all() {
        return service.all();
    }

    // POST - dodanie nowej rezerwacji
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public BookingResponseDTO create(
            @Valid @RequestBody NewBookingRequestDTO request
    ) {
        return service.create(request);
    }
}