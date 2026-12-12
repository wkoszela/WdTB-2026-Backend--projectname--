package pl.wsb.library.reader.dto;

import pl.wsb.library.reader.entity.Address;
import pl.wsb.library.reader.entity.Reader;

import java.time.LocalDate;

/** To, co klient API dostaje o czytelniku: bez konta użytkownika i bez listy wypożyczeń. */
public class ReaderResponseDTO {

    private final Long id;
    private final String fullName;
    private final String email;
    private final LocalDate registeredOn;
    private final Boolean active;
    private final String street;
    private final String city;
    private final String postalCode;

    public ReaderResponseDTO(Long id, String fullName, String email, LocalDate registeredOn,
                             Boolean active, String street, String city, String postalCode) {
        this.id = id;
        this.fullName = fullName;
        this.email = email;
        this.registeredOn = registeredOn;
        this.active = active;
        this.street = street;
        this.city = city;
        this.postalCode = postalCode;
    }

    // mapowanie encja → DTO w jednym miejscu; czytelnik może nie mieć adresu
    public static ReaderResponseDTO from(Reader r) {
        Address a = r.getAddress();
        return new ReaderResponseDTO(r.getId(), r.getFullName(), r.getEmail(), r.getRegisteredOn(),
                r.getActive(),
                a == null ? null : a.getStreet(),
                a == null ? null : a.getCity(),
                a == null ? null : a.getPostalCode());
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

    public String getStreet() {
        return street;
    }

    public String getCity() {
        return city;
    }

    public String getPostalCode() {
        return postalCode;
    }
}
