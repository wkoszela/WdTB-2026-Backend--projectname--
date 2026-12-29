package pl.wsb.kregielnia.reservation.web;

import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import pl.wsb.kregielnia.reservation.application.ReservationService;
import pl.wsb.kregielnia.reservation.dto.AlleyLoadResponseDTO;
import pl.wsb.kregielnia.reservation.dto.CreateReservationRequestDTO;
import pl.wsb.kregielnia.reservation.dto.ReservationResponseDTO;
import pl.wsb.kregielnia.reservation.dto.UpdateReservationStatusRequestDTO;

@RestController
@RequestMapping("/api/reservations")
public class ReservationController {

    private final ReservationService reservationService;

    public ReservationController(ReservationService reservationService) {
        this.reservationService = reservationService;
    }

    @GetMapping("/table-load")
    public List<AlleyLoadResponseDTO> tableLoad() {
        return reservationService.alleyLoad();
    }

    @GetMapping
    public List<ReservationResponseDTO> all() {
        return reservationService.findAll();
    }

    @GetMapping("/{id}")
    public ReservationResponseDTO byId(@PathVariable Long id) {
        return reservationService.findById(id);
    }

    @PostMapping
    public ResponseEntity<ReservationResponseDTO> create(
            @Valid @RequestBody CreateReservationRequestDTO request
    ) {
        ReservationResponseDTO created = reservationService.create(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(created.getId())
                .toUri();
        return ResponseEntity.created(location).body(created);
    }

    @PatchMapping("/{id}/status")
    public ReservationResponseDTO updateStatus(
            @PathVariable Long id,
            @Valid @RequestBody UpdateReservationStatusRequestDTO request
    ) {
        return reservationService.updateStatus(id, request.status());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        reservationService.delete(id);
        return ResponseEntity.noContent().build();
    }
}