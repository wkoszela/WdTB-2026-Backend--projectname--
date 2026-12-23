package pl.wsb.library.catalog.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "author")
public class Author {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "full_name", nullable = false, length = 80)
    private String fullName;

    @Column(name = "nationality", length = 40)
    private String nationality;

    @Column(name = "birth_year")
    private Integer birthYear;

    @Column(name = "biography", length = 500)
    private String biography;

    protected Author() {
    }

    public Author(String fullName, String nationality, Integer birthYear, String biography) {
        this.fullName = fullName;
        this.nationality = nationality;
        this.birthYear = birthYear;
        this.biography = biography;
    }

    public Long getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }

    public String getNationality() {
        return nationality;
    }

    public Integer getBirthYear() {
        return birthYear;
    }

    public String getBiography() {
        return biography;
    }
}
