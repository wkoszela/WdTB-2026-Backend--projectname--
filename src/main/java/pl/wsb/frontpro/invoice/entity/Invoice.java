package pl.wsb.frontpro.invoice.entity;

import jakarta.persistence.*;
import pl.wsb.frontpro.reservation.entity.Reservation;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "invoice")
public class Invoice {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "number", nullable = false, unique = true, length = 30)
    private String number;

    @Column(name = "issued_at", nullable = false)
    private LocalDate issuedAt;

    @Column(name = "net", nullable = false)
    private BigDecimal net;

    @Column(name = "gross", nullable = false)
    private BigDecimal gross;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "reservation_id", nullable = false, unique = true)
    private Reservation reservation;

    protected Invoice() {
    }

    public Invoice(String number, LocalDate issuedAt, BigDecimal net, BigDecimal gross, Reservation reservation) {
        this.number = number;
        this.issuedAt = issuedAt;
        this.net = net;
        this.gross = gross;
        this.reservation = reservation;
    }

    public Long getId() {
        return id;
    }

    public String getNumber() {
        return number;
    }

    public LocalDate getIssuedAt() {
        return issuedAt;
    }

    public BigDecimal getNet() {
        return net;
    }

    public BigDecimal getGross() {
        return gross;
    }

    public Reservation getReservation() {
        return reservation;
    }
}
