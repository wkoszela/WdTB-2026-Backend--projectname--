
package pl.wsb.foodloop.foodoffer.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import pl.wsb.foodloop.bakery.entity.Bakery;
import pl.wsb.foodloop.category.entity.Category;
import pl.wsb.foodloop.reservation.entity.Reservation;

@Entity
@Table(name = "food_offer")
public class FoodOffer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", nullable = false, length = 100)
    private String name;

    @Column(name = "description", length = 500)
    private String description;

    @Column(name = "price", nullable = false, precision = 8, scale = 2)
    private BigDecimal price;

    @Column(name = "quantity", nullable = false)
    private Integer quantity;

    @Column(name = "pickup_deadline", nullable = false)
    private LocalDateTime pickupDeadline;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private OfferStatus status;

    // Wiele ofert może należeć do jednej piekarni
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "bakery_id", nullable = false)
    private Bakery bakery;

    // Jedna oferta może mieć wiele rezerwacji
    @OneToMany(mappedBy = "foodOffer")
    private List<Reservation> reservations = new ArrayList<>();

    // Oferta może należeć do wielu kategorii
    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "food_offer_category",
            joinColumns = @JoinColumn(name = "food_offer_id"),
            inverseJoinColumns = @JoinColumn(name = "category_id")
    )
    private Set<Category> categories = new HashSet<>();

    protected FoodOffer() {
    }

    public FoodOffer(String name, String description, BigDecimal price,
                     Integer quantity, LocalDateTime pickupDeadline,
                     OfferStatus status, Bakery bakery) {
        this.name = name;
        this.description = description;
        this.price = price;
        this.quantity = quantity;
        this.pickupDeadline = pickupDeadline;
        this.status = status;
        this.bakery = bakery;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public LocalDateTime getPickupDeadline() {
        return pickupDeadline;
    }

    public OfferStatus getStatus() {
        return status;
    }

    public Bakery getBakery() {
        return bakery;
    }

    public List<Reservation> getReservations() {
        return reservations;
    }

    public Set<Category> getCategories() {
        return categories;
    }
}
