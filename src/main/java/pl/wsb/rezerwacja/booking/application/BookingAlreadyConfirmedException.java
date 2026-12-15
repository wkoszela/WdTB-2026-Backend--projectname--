
package pl.wsb.rezerwacja.booking.application;

public class BookingAlreadyConfirmedException extends RuntimeException {

    public BookingAlreadyConfirmedException(Long id) {
        super("Rezerwacja o id " + id + " jest potwierdzona i nie można jej usunąć");
    }
}
