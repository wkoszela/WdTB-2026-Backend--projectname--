
package pl.wsb.rezerwacja.booking.dto;

import java.math.BigDecimal;

public class RoomRevenueDTO {

    private final String roomName;
    private final long bookingsCount;
    private final BigDecimal totalRevenue;

    public RoomRevenueDTO(String roomName, long bookingsCount, BigDecimal totalRevenue) {
        this.roomName = roomName;
        this.bookingsCount = bookingsCount;
        this.totalRevenue = totalRevenue;
    }

    public String getRoomName() {
        return roomName;
    }

    public long getBookingsCount() {
        return bookingsCount;
    }

    public BigDecimal getTotalRevenue() {
        return totalRevenue;
    }
}
