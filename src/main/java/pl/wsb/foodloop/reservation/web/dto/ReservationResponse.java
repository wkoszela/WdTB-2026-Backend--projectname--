package pl.wsb.foodloop.reservation.web.dto;

import pl.wsb.foodloop.reservation.entity.Reservation;
import pl.wsb.foodloop.reservation.entity.ReservationStatus;

import java.time.LocalDateTime;

public record ReservationResponse(
        Long id,
        String customerName,
        String customerEmail,
        Integer quantity,
        LocalDateTime reservationDate,
        ReservationStatus status,
        Long foodOfferId,
        String foodOfferName
) {
    public static ReservationResponse from(Reservation r) {
        return new ReservationResponse(
                r.getId(),
                r.getCustomerName(),
                r.getCustomerEmail(),
                r.getQuantity(),
                r.getReservationDate(),
                r.getStatus(),
                r.getFoodOffer().getId(),
                r.getFoodOffer().getName());
    }
}