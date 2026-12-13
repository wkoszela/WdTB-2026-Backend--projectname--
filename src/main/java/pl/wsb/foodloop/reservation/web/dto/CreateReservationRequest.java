package pl.wsb.foodloop.reservation.web.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record CreateReservationRequest(
        @NotBlank @Size(max = 100) String customerName,
        @NotBlank @Email @Size(max = 120) String customerEmail,
        @NotNull @Positive Integer quantity,
        @NotNull Long foodOfferId,
        @NotNull Long userAccountId
) {
}