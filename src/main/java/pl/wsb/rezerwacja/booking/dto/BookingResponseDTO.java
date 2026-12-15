package pl.wsb.rezerwacja.booking.dto;

import pl.wsb.rezerwacja.booking.entity.Booking;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public class BookingResponseDTO {

    private final Long id;
    private final String roomName;
    private final String clientCompany;
    private final LocalDateTime startTime;
    private final LocalDateTime endTime;
    private final BigDecimal totalPrice;
    private final boolean confirmed;

    public BookingResponseDTO(Long id, String roomName, String clientCompany,
                              LocalDateTime startTime, LocalDateTime endTime,
                              BigDecimal totalPrice, boolean confirmed) {
        this.id = id;
        this.roomName = roomName;
        this.clientCompany = clientCompany;
        this.startTime = startTime;
        this.endTime = endTime;
        this.totalPrice = totalPrice;
        this.confirmed = confirmed;
    }

    public static BookingResponseDTO from(Booking b) {
        return new BookingResponseDTO(
                b.getId(),
                b.getRoom().getName(),
                b.getClient().getCompanyName(),
                b.getStartTime(),
                b.getEndTime(),
                b.getTotalPrice(),
                Boolean.TRUE.equals(b.getConfirmed())
        );
    }

    public Long getId() { return id; }
    public String getRoomName() { return roomName; }
    public String getClientCompany() { return clientCompany; }
    public LocalDateTime getStartTime() { return startTime; }
    public LocalDateTime getEndTime() { return endTime; }
    public BigDecimal getTotalPrice() { return totalPrice; }
    public boolean isConfirmed() { return confirmed; }
}