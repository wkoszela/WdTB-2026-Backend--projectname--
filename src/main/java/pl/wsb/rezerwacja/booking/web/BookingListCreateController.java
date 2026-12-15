package pl.wsb.rezerwacja.booking.web;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import pl.wsb.rezerwacja.booking.application.BookingCreateService;
import pl.wsb.rezerwacja.booking.dto.BookingResponseDTO;
import pl.wsb.rezerwacja.booking.dto.NewBookingRequestDTO;
import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/bookings")
public class BookingListCreateController {

    private final BookingCreateService service;

    public BookingListCreateController(BookingCreateService service) {
        this.service = service;
    }

    @GetMapping
    public List<BookingResponseDTO> all() {
        return service.all();
    }

    @PostMapping
    public ResponseEntity<BookingResponseDTO> create(@Valid @RequestBody NewBookingRequestDTO request) {
        BookingResponseDTO saved = service.create(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(saved.getId())
                .toUri();
        return ResponseEntity.created(location).body(saved);
    }
}