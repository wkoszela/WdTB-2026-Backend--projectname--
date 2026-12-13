package pl.wsb.foodloop.reservation.web;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pl.wsb.foodloop.reservation.application.ReservationService;
import pl.wsb.foodloop.reservation.web.dto.CreateReservationRequest;
import pl.wsb.foodloop.reservation.web.dto.ReservationResponse;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/reservations")
public class ReservationController {

    private final ReservationService service;

    public ReservationController(ReservationService service) {
        this.service = service;
    }

    @GetMapping
    public List<ReservationResponse> list() {
        return service.findAll();
    }

    @PostMapping
    public ResponseEntity<ReservationResponse> create(
            @Valid @RequestBody CreateReservationRequest request) {
        ReservationResponse created = service.create(request);
        return ResponseEntity
                .created(URI.create("/api/reservations/" + created.id()))
                .body(created);
    }
}