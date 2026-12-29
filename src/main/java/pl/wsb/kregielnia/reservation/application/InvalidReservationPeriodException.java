package pl.wsb.kregielnia.reservation.application;

import java.time.LocalDateTime;

public class InvalidReservationPeriodException extends RuntimeException {
    public InvalidReservationPeriodException(LocalDateTime startTime, LocalDateTime endTime) {
        super("Niepoprawny okres rezerwacji: " + startTime + " - " + endTime);
    }
}