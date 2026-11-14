package pl.wsb.zaklepmiejsce.booking.entity;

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
import pl.wsb.zaklepmiejsce.account.domain.UserAccount;
import pl.wsb.zaklepmiejsce.desk.entity.Desk;

import java.time.LocalDate;

@Entity
@Table(name = "desk_booking")
public class DeskBooking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "resource_code", nullable = false, length = 20)
    private String resourceCode;

    @Column(name = "user_email", nullable = false, length = 120)
    private String userEmail;

    @Column(name = "booking_date", nullable = false)
    private LocalDate bookingDate;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private BookingStatus status;

    @Column(name = "notes", length = 200)
    private String notes;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "desk_id", nullable = false)
    private Desk desk;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_account_id", nullable = false)
    private UserAccount userAccount;

    protected DeskBooking() {
    }

    public DeskBooking(String resourceCode, String userEmail, LocalDate bookingDate, BookingStatus status, String notes, Desk desk, UserAccount userAccount) {
        this.resourceCode = resourceCode;
        this.userEmail = userEmail;
        this.bookingDate = bookingDate;
        this.status = status;
        this.notes = notes;
        this.desk = desk;
        this.userAccount = userAccount;
    }

    public Long getId() {
        return id;
    }

    public String getResourceCode() {
        return resourceCode;
    }

    public String getUserEmail() {
        return userEmail;
    }

    public LocalDate getBookingDate() {
        return bookingDate;
    }

    public BookingStatus getStatus() {
        return status;
    }

    public String getNotes() {
        return notes;
    }

    public Desk getDesk() {
        return desk;
    }

    public UserAccount getUserAccount() {
        return userAccount;
    }
}
