package pl.wsb.kregielnia.reservation.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import pl.wsb.kregielnia.alley.entity.BowlingAlley;
import pl.wsb.kregielnia.clients.entity.Client;

import java.time.LocalDateTime;

@Entity
@Table(name = "reservations")
public class Reservation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_rezewacji")
    private Long idRezewacji;

    @Column(name = "timestamp", nullable = false)
    private LocalDateTime timestamp;

    @Column(name = "dane_klienta", length = 150)
    private String daneKlienta;

    @Enumerated(EnumType.STRING)
    @Column(name = "status_rezerwacji", nullable = false, length = 30)
    private ReservationStatus statusRezerwacji;

    @Column(name = "id_zamowienia")
    private Long idZamowienia;

    @Embedded
    private ReservationPeriod reservationPeriod;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "bowling_alley_id", nullable = false)
    private BowlingAlley bowlingAlley;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "clients_id", nullable = false)
    private Client client;

    public Reservation() {
    }

    public Reservation(
            LocalDateTime timestamp,
            String daneKlienta,
            ReservationStatus statusRezerwacji,
            Long idZamowienia,
            ReservationPeriod reservationPeriod,
            BowlingAlley bowlingAlley,
            Client client
    ) {
        this.timestamp = timestamp;
        this.daneKlienta = daneKlienta;
        this.statusRezerwacji = statusRezerwacji;
        this.idZamowienia = idZamowienia;
        this.reservationPeriod = reservationPeriod;
        this.bowlingAlley = bowlingAlley;
        this.client = client;
    }

    public Long getIdRezewacji() {
        return idRezewacji;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public String getDaneKlienta() {
        return daneKlienta;
    }

    public ReservationStatus getStatusRezerwacji() {
        return statusRezerwacji;
    }

    public void updateStatus(ReservationStatus status) {
        this.statusRezerwacji = status;
    }


    public Long getIdZamowienia() {
        return idZamowienia;
    }

    public ReservationPeriod getReservationPeriod() {
        return reservationPeriod;
    }

    public BowlingAlley getBowlingAlley() {
        return bowlingAlley;
    }

    public Client getClient() {
        return client;
    }
}