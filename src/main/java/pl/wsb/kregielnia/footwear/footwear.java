package pl.wsb.kregielnia.footwear.entity;

import jakarta.persistence.Column;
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
import pl.wsb.kregielnia.reservation.entity.Reservation;

@Entity
@Table(name = "footwear")
public class footwear {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_obuwia")
    private Long idObuwia;

    @Column(name = "rozmiar", nullable = false)
    private Double rozmiar;

    @Enumerated(EnumType.STRING)
    @Column(name = "dostepnosc", nullable = false, length = 30)
    private ShoeStatus dostepnosc;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_rezerwacji")
    private Reservation reservation;

    @Enumerated(EnumType.STRING)
    @Column(name = "plec", nullable = false, length = 20)
    private ShoeGender plec;

    protected footwear() {
    }

    public footwear(Double rozmiar, ShoeStatus dostepnosc, Reservation reservation, ShoeGender plec) {
        this.rozmiar = rozmiar;
        this.dostepnosc = dostepnosc;
        this.reservation = reservation;
        this.plec = plec;
    }

    public Long getIdObuwia() {
        return idObuwia;
    }

    public Double getRozmiar() {
        return rozmiar;
    }

    public ShoeStatus getDostepnosc() {
        return dostepnosc;
    }

    public Reservation getReservation() {
        return reservation;
    }

    public ShoeGender getPlec() {
        return plec;
    }
}