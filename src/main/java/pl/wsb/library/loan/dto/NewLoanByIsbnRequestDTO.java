package pl.wsb.library.loan.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

// dane od klienta: którą książkę (ISBN), komu (e-mail czytelnika) i na ile dni
public record NewLoanByIsbnRequestDTO(
        @NotBlank String isbn,
        @NotBlank @Email String readerEmail,
        @Min(1) @Max(60) int days) {
}
