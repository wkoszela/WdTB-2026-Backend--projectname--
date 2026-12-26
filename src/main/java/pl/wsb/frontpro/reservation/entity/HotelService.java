package pl.wsb.frontpro.reservation.entity;

import jakarta.persistence.*;
import pl.wsb.frontpro.account.domain.UserAccount;

import java.math.BigDecimal;

@Entity
@Table(name = "hotel_service")
public class HotelService {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", nullable = false, unique = true, length = 80)
    private String name;

    @Column(name = "description", length = 255)
    private String description;

    @Column(name = "price", nullable = false)
    private BigDecimal price;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_account_id", nullable = false)
    private UserAccount createdBy;

    protected HotelService() {
    }

    public HotelService(String name, String description, BigDecimal price, UserAccount createdBy) {
        this.name = name;
        this.description = description;
        this.price = price;
        this.createdBy = createdBy;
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

    public UserAccount getCreatedBy() {
        return createdBy;
    }
}
