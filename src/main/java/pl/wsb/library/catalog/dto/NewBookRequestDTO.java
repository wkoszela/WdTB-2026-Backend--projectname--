package pl.wsb.library.catalog.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

// nowa książka w żądaniu POST; id nadaje baza
public class NewBookRequestDTO {

    @NotBlank
    @Size(max = 120)
    private String title;

    @NotBlank
    @Size(max = 20)
    private String isbn;

    @NotNull
    @Positive
    private Integer publicationYear;

    @NotNull
    @Positive
    private Integer pages;

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }
    public Integer getPublicationYear() { return publicationYear; }
    public void setPublicationYear(Integer publicationYear) { this.publicationYear = publicationYear; }
    public Integer getPages() { return pages; }
    public void setPages(Integer pages) { this.pages = pages; }
}
