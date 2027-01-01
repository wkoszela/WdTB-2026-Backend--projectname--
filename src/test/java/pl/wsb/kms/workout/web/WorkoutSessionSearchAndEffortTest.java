package pl.wsb.kms.workout.web;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import org.springframework.transaction.annotation.Transactional;

import static org.hamcrest.Matchers.containsInAnyOrder;
import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

// in-memory database filled from data.sql; every test is rolled back
@SpringBootTest
@AutoConfigureMockMvc
@AutoConfigureTestDatabase
@Transactional
class WorkoutSessionSearchAndEffortTest {

    @Autowired
    private MockMvc mvc;

    @Test
    @DisplayName("GET /search returns only the sessions of the given trainee")
    void searchByTraineeName() throws Exception {
        mvc.perform(get("/api/workout-sessions/search").param("traineeName", "Michal Kowalczyk"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[*].id", containsInAnyOrder(1, 2)));
    }

    @Test
    @DisplayName("GET /search returns an empty list when no trainee matches")
    void searchWithoutMatches() throws Exception {
        mvc.perform(get("/api/workout-sessions/search").param("traineeName", "Nobody"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(0)));
    }

    @Test
    @DisplayName("PATCH /{id}/perceived-effort changes the value and later reads return it")
    void updatePerceivedEffort() throws Exception {
        mvc.perform(patchEffort(1, 10))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.perceivedEffort").value(10));

        mvc.perform(get("/api/workout-sessions/1"))
                .andExpect(jsonPath("$.perceivedEffort").value(10));
    }

    @Test
    @DisplayName("PATCH with a value outside the 1-10 scale gives 400")
    void rejectsEffortOutsideScale() throws Exception {
        mvc.perform(patchEffort(1, 11)).andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("PATCH for an unknown id gives 404 as ProblemDetail")
    void unknownSession() throws Exception {
        mvc.perform(patchEffort(999, 5))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.detail").value("Workout session not found: 999"));
    }

    private static MockHttpServletRequestBuilder patchEffort(long id, int value) {
        return patch("/api/workout-sessions/{id}/perceived-effort", id)
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"perceivedEffort\": " + value + "}");
    }
}
