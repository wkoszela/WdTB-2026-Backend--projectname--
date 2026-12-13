package pl.wsb.foodloop.reservation.application;

public class NotEnoughQuantityException extends RuntimeException {
    public NotEnoughQuantityException(String offerName, int available, int requested) {
        super("Oferta '" + offerName + "' ma dostępne " + available
                + " szt., a zarezerwować chcesz " + requested);
    }
}