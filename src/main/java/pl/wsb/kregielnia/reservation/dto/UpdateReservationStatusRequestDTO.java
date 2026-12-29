package pl.wsb.kregielnia.reservation.dto;

import jakarta.validation.constraints.NotNull;
import pl.wsb.kregielnia.reservation.entity.ReservationStatus;

public record UpdateReservationStatusRequestDTO(
        @NotNull ReservationStatus status
) {
}