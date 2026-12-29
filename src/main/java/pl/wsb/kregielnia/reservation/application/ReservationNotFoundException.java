package pl.wsb.kregielnia.reservation.application;

public class ReservationNotFoundException extends RuntimeException {
    public ReservationNotFoundException(Long id) {
        super("Nie znaleziono rezerwacji o id: " + id);
    }
}