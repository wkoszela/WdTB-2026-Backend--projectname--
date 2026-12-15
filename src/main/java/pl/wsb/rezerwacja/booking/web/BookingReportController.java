
package pl.wsb.rezerwacja.booking.web;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pl.wsb.rezerwacja.booking.application.BookingReportService;
import pl.wsb.rezerwacja.booking.dto.RoomRevenueDTO;

import java.util.List;

@RestController
@RequestMapping("/api/bookings")
public class BookingReportController {

    private final BookingReportService service;

    public BookingReportController(BookingReportService service) {
        this.service = service;
    }

    @GetMapping("/revenue-report")
    public List<RoomRevenueDTO> revenueReport() {
        return service.revenueReport();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
