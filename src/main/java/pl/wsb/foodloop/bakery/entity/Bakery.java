package pl.wsb.foodloop.bakery.entity;
import pl.wsb.foodloop.foodoffer.entity.FoodOffer;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "bakery")
public class Bakery {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String street;

    @Column(nullable = false)
    private String city;

    @Column(nullable = false)
    private String postalCode;

    @Column(nullable = false)
    private String contactEmail;

    @Column(nullable = false)
    private Boolean active;

    @OneToMany(mappedBy = "bakery")
    private List<FoodOffer> foodOffers = new ArrayList<>();

    protected Bakery() {
    }

    public Bakery(String name, String street, String city,
                  String postalCode, String contactEmail, Boolean active) {
        this.name = name;
        this.street = street;
        this.city = city;
        this.postalCode = postalCode;
        this.contactEmail = contactEmail;
        this.active = active;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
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

    public String getContactEmail() {
        return contactEmail;
    }

    public Boolean getActive() {
        return active;
    }

    public List<FoodOffer> getFoodOffers() {
        return foodOffers;
    }
}
