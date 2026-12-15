package pl.wsb.rezerwacja.booking.web;

import org.springframework.web.bind.annotation.*;
import pl.wsb.rezerwacja.booking.application.BookingDetailsService;
import pl.wsb.rezerwacja.booking.dto.BookingResponseDTO;

@RestController
@RequestMapping("/api/bookings")
public class BookingDetailsController {

    private final BookingDetailsService service;

    public BookingDetailsController(BookingDetailsService service) {
        this.service = service;
    }

    @GetMapping("/{id}")
    public BookingResponseDTO byId(@PathVariable Long id) {
        return service.byId(id);
    }

    @PatchMapping("/{id}/confirm")
    public BookingResponseDTO confirm(@PathVariable Long id) {
        return service.confirm(id);
    }
}