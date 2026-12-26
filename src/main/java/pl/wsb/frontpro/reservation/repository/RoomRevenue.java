package pl.wsb.frontpro.reservation.repository;

import java.math.BigDecimal;

public interface RoomRevenue {

    String getRoomNumber();

    long getReservations();

    BigDecimal getRevenue();
}
