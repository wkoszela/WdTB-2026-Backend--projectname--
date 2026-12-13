package pl.wsb.bojo.booking.projection;

import java.math.BigDecimal;

public interface FacilityRevenueProjection {

    String getFacilityName();

    Long getBookingCount();

    BigDecimal getTotalRevenue();
}