package pl.wsb.zaklepmiejsce.room.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "equipment")
public class Equipment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", nullable = false, unique = true, length = 60)
    private String name;

    @Column(name = "category", nullable = false, length = 30)
    private String category;

    @Column(name = "brand", length = 40)
    private String brand;

    @Column(name = "description", length = 200)
    private String description;

    protected Equipment() {
    }

    public Equipment(String name, String category, String brand, String description) {
        this.name = name;
        this.category = category;
        this.brand = brand;
        this.description = description;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public String getBrand() {
        return brand;
    }

    public String getDescription() {
        return description;
    }
}
