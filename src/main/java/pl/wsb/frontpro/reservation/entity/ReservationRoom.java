package pl.wsb.frontpro.reservation.entity;

import jakarta.persistence.*;
import pl.wsb.frontpro.room.entity.Room;

import java.math.BigDecimal;

@Entity
@Table(name = "reservation_room")
public class ReservationRoom {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "reservation_id", nullable = false)
    private Reservation reservation;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "room_id", nullable = false)
    private Room room;

    @Column(name = "price_per_night", nullable = false)
    private BigDecimal pricePerNight;

    @Column(name = "guests_count", nullable = false)
    private Integer guestsCount;

    protected ReservationRoom() {
    }

    public ReservationRoom(Reservation reservation, Room room, BigDecimal pricePerNight, Integer guestsCount) {
        this.reservation = reservation;
        this.room = room;
        this.pricePerNight = pricePerNight;
        this.guestsCount = guestsCount;
    }

    public Long getId() {
        return id;
    }

    public Reservation getReservation() {
        return reservation;
    }

    public Room getRoom() {
        return room;
    }

    public BigDecimal getPricePerNight() {
        return pricePerNight;
    }

    public Integer getGuestsCount() {
        return guestsCount;
    }
}
