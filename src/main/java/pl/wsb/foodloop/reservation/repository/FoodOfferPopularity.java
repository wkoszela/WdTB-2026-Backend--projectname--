package pl.wsb.foodloop.reservation.repository;



public interface FoodOfferPopularity {

    String getOfferName();

    Long getReservationCount();

    Long getReservedQuantity();
}