package pl.wsb.library.loan.web;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

// sprawdza endpointy przez HTTP na danych z data.sql; @Transactional cofa zapis po każdym teście
@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class LoanControllerTest {

    @Autowired
    private MockMvc mvc;

    @Test
    void booksReportCountsLoansPerBook() throws Exception {
        mvc.perform(get("/api/loans/report/books"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(3))
                .andExpect(jsonPath("$[0].loans").value(1));
    }

    @Test
    void borrowByIsbnCreatesLoan() throws Exception {
        mvc.perform(post("/api/loans/by-isbn").contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"isbn": "9788375780635", "readerEmail": "jan.nowak@example.com", "days": 14}
                                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.bookTitle").value("Ostatnie życzenie"))
                .andExpect(jsonPath("$.readerName").value("Jan Nowak"))
                .andExpect(jsonPath("$.status").value("ACTIVE"));
    }

    @Test
    void borrowByIsbnRejectsInvalidRequest() throws Exception {
        mvc.perform(post("/api/loans/by-isbn").contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"isbn": "", "readerEmail": "to-nie-email", "days": 0}
                                """))
                .andExpect(status().isBadRequest());
    }
}
