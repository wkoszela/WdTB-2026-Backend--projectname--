
package pl.wsb.foodloop.reservation.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import pl.wsb.foodloop.foodoffer.entity.FoodOffer;
import pl.wsb.foodloop.account.domain.UserAccount;
import jakarta.persistence.*;

@Entity
@Table(name = "reservation")
public class Reservation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "customer_name", nullable = false, length = 100)
    private String customerName;

    @Column(name = "customer_email", nullable = false, length = 120)
    private String customerEmail;

    @Column(name = "quantity", nullable = false)
    private Integer quantity;

    @Column(name = "reservation_date", nullable = false)
    private LocalDateTime reservationDate;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private ReservationStatus status;

    protected Reservation() {
    }

    public Reservation(String customerName, String customerEmail,
                       Integer quantity, LocalDateTime reservationDate,
                       ReservationStatus status, FoodOffer foodOffer,
                       UserAccount userAccount) {
        this.customerName = customerName;
        this.customerEmail = customerEmail;
        this.quantity = quantity;
        this.reservationDate = reservationDate;
        this.status = status;
        this.foodOffer = foodOffer;
        this.userAccount = userAccount;
    }

    public Long getId() {
        return id;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getCustomerEmail() {
        return customerEmail;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public LocalDateTime getReservationDate() {
        return reservationDate;
    }

    public ReservationStatus getStatus() {
        return status;
    }

    public FoodOffer getFoodOffer() {
        return foodOffer;
    }

    public UserAccount getUserAccount() {
        return userAccount;
    }

    // Wiele rezerwacji może dotyczyć jednej oferty
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "food_offer_id", nullable = false)
    private FoodOffer foodOffer;

    // Wiele rezerwacji może należeć do jednego konta
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_account_id", nullable = false)
    private UserAccount userAccount;
}
