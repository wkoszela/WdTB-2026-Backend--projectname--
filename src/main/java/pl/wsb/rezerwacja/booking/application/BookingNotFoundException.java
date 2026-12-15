package pl.wsb.rezerwacja.booking.application;

public class BookingNotFoundException extends RuntimeException {

    public BookingNotFoundException(Long id) {
        super("Nie znaleziono rezerwacji o id: " + id);
    }
}