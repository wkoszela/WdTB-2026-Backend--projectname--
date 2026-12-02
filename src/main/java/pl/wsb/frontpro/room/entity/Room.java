package pl.wsb.frontpro.room.entity;

import jakarta.persistence.*;
import pl.wsb.frontpro.reservation.entity.ReservationRoom;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "room")
public class Room {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "number", nullable = false, unique = true)
    private String number;

    @Column(name = "floor", nullable = false)
    private Integer floor;

    @Column(name = "capacity", nullable = false)
    private Integer capacity;

    @Column(name = "price_per_night", nullable = false)
    private BigDecimal pricePerNight;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private RoomStatus status;

    @OneToMany(mappedBy = "room")
    private List<ReservationRoom> reservationRooms = new ArrayList<>();

    protected Room() {
    }

    public Room(String number, Integer floor, Integer capacity, BigDecimal pricePerNight, RoomStatus status) {
        this.number = number;
        this.floor = floor;
        this.capacity = capacity;
        this.pricePerNight = pricePerNight;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public String getNumber() {
        return number;
    }

    public Integer getFloor() {
        return floor;
    }

    public Integer getCapacity() {
        return capacity;
    }

    public BigDecimal getPricePerNight() {
        return pricePerNight;
    }

    public RoomStatus getStatus() {
        return status;
    }

    public List<ReservationRoom> getReservationRooms() {
        return reservationRooms;
    }
}
