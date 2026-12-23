package pl.wsb.library.reader.entity;

import jakarta.persistence.*;
import pl.wsb.library.account.domain.UserAccount;
import pl.wsb.library.loan.entity.Loan;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "reader")
public class Reader {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "full_name", nullable = false, length = 80)
    private String fullName;

    @Column(name = "email", nullable = false, unique = true, length = 120)
    private String email;

    @Column(name = "registered_on", nullable = false)
    private LocalDate registeredOn;

    @Column(name = "active", nullable = false)
    private Boolean active;

    @Embedded
    private Address address;

    // jeden-do-jednego: czytelnik może mieć konto użytkownika w systemie
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_account_id", unique = true)
    private UserAccount account;

    // jeden-do-wielu: wypożyczenia czytelnika (druga strona Loan.reader)
    @OneToMany(mappedBy = "reader")
    private List<Loan> loans = new ArrayList<>();

    protected Reader() {
    }

    public Reader(String fullName, String email, LocalDate registeredOn,
                  Boolean active, Address address, UserAccount account) {
        this.fullName = fullName;
        this.email = email;
        this.registeredOn = registeredOn;
        this.active = active;
        this.address = address;
        this.account = account;
    }

    public Long getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }

    public String getEmail() {
        return email;
    }

    public LocalDate getRegisteredOn() {
        return registeredOn;
    }

    public Boolean getActive() {
        return active;
    }

    public Address getAddress() {
        return address;
    }

    public UserAccount getAccount() {
        return account;
    }

    // dezaktywacja czytelnika (PATCH /api/readers/{id}/deactivate)
    public void deactivate() {
        this.active = false;
    }

    public List<Loan> getLoans() {
        return loans;
    }
}
