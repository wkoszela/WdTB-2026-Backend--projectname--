package pl.wsb.bojo.booking.dto;

import pl.wsb.bojo.booking.entity.Booking;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class BookingResponseDTO {

    private final Long id;
    private final String customerName;
    private final LocalDateTime startAt;
    private final LocalDateTime endAt;
    private final BigDecimal totalPrice;
    private final Boolean confirmed;
    private final Long facilityId;
    private final Long customerId;

    public BookingResponseDTO(
            Long id,
            String customerName,
            LocalDateTime startAt,
            LocalDateTime endAt,
            BigDecimal totalPrice,
            Boolean confirmed,
            Long facilityId,
            Long customerId
    ) {
        this.id = id;
        this.customerName = customerName;
        this.startAt = startAt;
        this.endAt = endAt;
        this.totalPrice = totalPrice;
        this.confirmed = confirmed;
        this.facilityId = facilityId;
        this.customerId = customerId;
    }

    public static BookingResponseDTO from(Booking booking) {
        return new BookingResponseDTO(
                booking.getId(),
                booking.getCustomerName(),
                booking.getStartAt(),
                booking.getEndAt(),
                booking.getTotalPrice(),
                booking.getConfirmed(),
                booking.getFacility().getId(),
                booking.getCustomer().getId()
        );
    }

    public Long getId() {
        return id;
    }

    public String getCustomerName() {
        return customerName;
    }

    public LocalDateTime getStartAt() {
        return startAt;
    }

    public LocalDateTime getEndAt() {
        return endAt;
    }

    public BigDecimal getTotalPrice() {
        return totalPrice;
    }

    public Boolean getConfirmed() {
        return confirmed;
    }

    public Long getFacilityId() {
        return facilityId;
    }

    public Long getCustomerId() {
        return customerId;
    }
}