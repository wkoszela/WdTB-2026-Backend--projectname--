package pl.wsb.frontpro.reservation.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "reservation_hotel_service")
public class ReservationHotelService {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "reservation_id", nullable = false)
    private Reservation reservation;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "hotel_service_id", nullable = false)
    private HotelService hotelService;

    @Column(name = "quantity", nullable = false)
    private Integer quantity;

    @Column(name = "note", length = 120)
    private String note;

    protected ReservationHotelService() {
    }

    public ReservationHotelService(Reservation reservation, HotelService hotelService, Integer quantity, String note) {
        this.reservation = reservation;
        this.hotelService = hotelService;
        this.quantity = quantity;
        this.note = note;
    }

    public Long getId() {
        return id;
    }

    public Reservation getReservation() {
        return reservation;
    }

    public HotelService getHotelService() {
        return hotelService;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public String getNote() {
        return note;
    }
}
