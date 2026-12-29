package pl.wsb.kregielnia.alley.entity;

import jakarta.persistence.*;
import pl.wsb.kregielnia.reservation.entity.Reservation;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "bowling_alley")
public class BowlingAlley {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_alejki")
    private Long idAlejki;

    @Column(name = "numer_alejki", nullable = false, unique = true)
    private Integer numerAlejki;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 30)
    private AlleyStatus status;

    @Column(name = "nazwa_toru", length = 50)
    private String nazwaToru;

    @Column(name = "czy_dla_dzieci", nullable = false)
    private Boolean czyDlaDzieci;

    @OneToMany(mappedBy = "bowlingAlley")
    private List<Reservation> reservations = new ArrayList<>();

    protected BowlingAlley() {
    }

    public BowlingAlley(Integer numerAlejki, AlleyStatus status, String nazwaToru, Boolean czyDlaDzieci) {
        this.numerAlejki = numerAlejki;
        this.status = status;
        this.nazwaToru = nazwaToru;
        this.czyDlaDzieci = czyDlaDzieci;
    }

    public Long getIdAlejki() {
        return idAlejki;
    }

    public Integer getNumerAlejki() {
        return numerAlejki;
    }

    public AlleyStatus getStatus() {
        return status;
    }

    public String getNazwaToru() {
        return nazwaToru;
    }

    public Boolean getCzyDlaDzieci() {
        return czyDlaDzieci;
    }

    public List<Reservation> getReservations() {
        return reservations;
    }
}