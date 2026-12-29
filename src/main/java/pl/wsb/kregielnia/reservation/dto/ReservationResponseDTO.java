package pl.wsb.kregielnia.reservation.dto;

import java.time.LocalDateTime;
import pl.wsb.kregielnia.reservation.entity.Reservation;

public class ReservationResponseDTO {

    private final Long id;
    private final String status;
    private final LocalDateTime timestamp;

    public ReservationResponseDTO(Long id, String status, LocalDateTime timestamp) {
        this.id = id;
        this.status = status;
        this.timestamp = timestamp;
    }

    public static ReservationResponseDTO from(Reservation reservation) {
        return new ReservationResponseDTO(
                reservation.getIdRezewacji(),
                reservation.getStatusRezerwacji() != null
                        ? reservation.getStatusRezerwacji().name()
                        : null,
                reservation.getTimestamp()
        );
    }

    public Long getId() {
        return id;
    }

    public String getStatus() {
        return status;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }
}