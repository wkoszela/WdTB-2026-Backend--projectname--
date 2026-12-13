package pl.wsb.foodloop.reservation.application;

public class ReservationNotFoundException extends ResourceNotFoundException {
    public ReservationNotFoundException(Long id) {
        super("Nie znaleziono rezerwacji o id " + id);
    }
}