package pl.wsb.kregielnia.reservation.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

public record CreateReservationRequestDTO(
        @NotNull Long bowlingAlleyId,
        @NotNull Long clientId,
        @NotNull LocalDateTime startTime,
        @NotNull LocalDateTime endTime,
        @NotBlank String clientDetails
) {
}