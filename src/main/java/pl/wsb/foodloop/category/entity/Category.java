
package pl.wsb.foodloop.category.entity;

import jakarta.persistence.*;
import pl.wsb.foodloop.foodoffer.entity.FoodOffer;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "category")
public class Category {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String name;

    @Column(nullable = false)
    private String description;

    @Column(nullable = false, unique = true)
    private String code;

    @Column(nullable = false)
    private Boolean active;

    @ManyToMany(mappedBy = "categories", fetch = FetchType.LAZY)
    private Set<FoodOffer> foodOffers = new HashSet<>();

    protected Category() {
    }

    public Category(String name, String description,
                    String code, Boolean active) {
        this.name = name;
        this.description = description;
        this.code = code;
        this.active = active;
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

    public String getCode() {
        return code;
    }

    public Boolean getActive() {
        return active;
    }

    public Set<FoodOffer> getFoodOffers() {
        return foodOffers;
    }
}
