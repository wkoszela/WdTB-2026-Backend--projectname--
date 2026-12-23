package pl.wsb.library.reader.web;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

// endpointy czytelników przez HTTP na danych z data.sql; @Transactional cofa zmiany po każdym teście
@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class ReaderControllerTest {

    @Autowired
    private MockMvc mvc;

    @Test
    void byIdReturnsReader() throws Exception {
        mvc.perform(get("/api/readers/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.fullName").value("Anna Kowalska"));
    }

    @Test
    void byIdOfMissingReaderIs404() throws Exception {
        mvc.perform(get("/api/readers/999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404));
    }

    @Test
    void deactivateSetsActiveFalse() throws Exception {
        mvc.perform(patch("/api/readers/1/deactivate"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.active").value(false));
    }

    @Test
    void registerWithUsedEmailIs409() throws Exception {
        mvc.perform(post("/api/readers").contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"fullName": "Anna Druga", "email": "anna.kowalska@example.com"}
                                """))
                .andExpect(status().isConflict());
    }
}
