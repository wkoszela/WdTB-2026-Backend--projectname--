package pl.wsb.library.reader.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/** Dane od klienta przy dodawaniu czytelnika. Bez id, daty rejestracji i statusu: te ustawia serwis. */
public class NewReaderRequestDTO {

    @NotBlank
    @Size(max = 80)
    private String fullName;

    @NotBlank
    @Email
    @Size(max = 120)
    private String email;

    // adres jest opcjonalny, tak jak kolumny w encji Address
    @Size(max = 80)
    private String street;

    @Size(max = 50)
    private String city;

    @Size(max = 10)
    private String postalCode;

    public NewReaderRequestDTO() {
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getStreet() {
        return street;
    }

    public void setStreet(String street) {
        this.street = street;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getPostalCode() {
        return postalCode;
    }

    public void setPostalCode(String postalCode) {
        this.postalCode = postalCode;
    }
}
